package org.pm.consultationservice.service;

import feign.FeignException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.pm.consultationservice.DTO.AppointmentResponseDTO;
import org.pm.consultationservice.DTO.ConsultationRequestDTO;
import org.pm.consultationservice.DTO.ConsultationResponseDTO;
import org.pm.consultationservice.client.AppointmentClient;
import org.pm.consultationservice.client.DoctorClient;
import org.pm.consultationservice.client.PatientClient;
import org.pm.consultationservice.exception.AppointmentNotFoundException;
import org.pm.consultationservice.exception.ConsultationNotFoundException;
import org.pm.consultationservice.exception.DoctorNotFoundException;
import org.pm.consultationservice.exception.PatientNotFoundException;
import org.pm.consultationservice.model.Consultation;
import org.pm.consultationservice.repository.ConsultationRepository;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
public class ConsultationService {

    private final ConsultationRepository consultationRepository;
    private final PatientClient patientClient;
    private final DoctorClient doctorClient;
    private final AppointmentClient appointmentClient;

    public ConsultationService(ConsultationRepository consultationRepository, PatientClient patientClient, DoctorClient doctorClient, AppointmentClient appointmentClient) {
        this.consultationRepository = consultationRepository;
        this.patientClient = patientClient;
        this.doctorClient = doctorClient;
        this.appointmentClient = appointmentClient;
    }

    public ConsultationResponseDTO createConsultation(ConsultationRequestDTO request){

        validatePatient(request.getPatientId());
        validateDoctor(request.getDoctorId());
        validateAppointment(request.getAppointmentId());

        consultationRepository.findByAppointmentId(request.getAppointmentId())
                    .ifPresent(c -> {
                        throw new RuntimeException("Consultation already exist.");
                    });

        Long sequence = consultationRepository.getNextConsultationSequence();

        Consultation consultation =
                Consultation.builder()
                        .consultationCode("CON-" + LocalDate.now().getYear() + "-" + String.format("%05d", sequence))
                        .patientId(request.getPatientId())
                        .doctorId(request.getDoctorId())
                        .appointmentId(request.getAppointmentId())
                        .symptoms(request.getSymptoms())
                        .diagnosis(request.getDiagnosis())
                        .prescription(request.getPrescription())
                        .notes(request.getNotes())
                        .consultationDate(LocalDateTime.now())
                        .build();

        Consultation saved = consultationRepository.save(consultation);
//kafka ya sagga lgana hai kyuki consultation me to data save hoga prr agar appointment me fail ho gya uss case me
        try{
            appointmentClient.updateStatus(request.getAppointmentId(), "COMPLETED");
        }catch (Exception e){
            log.error("Failed to update appointment status", e);
        }



        return map(saved);
    }

    public ConsultationResponseDTO getConsultation(Long id){
        Consultation consultation = consultationRepository.findById(id)
                .orElseThrow(()-> new ConsultationNotFoundException("Consultation with id [] not found", id));
        return map(consultation);
    }

    public List<ConsultationResponseDTO> getConsultationsByPatientId(Long patientId){
        List<Consultation> consultations;
        try {
            consultations = consultationRepository.findByPatientId(patientId);
        }catch (RuntimeException e){
            throw new PatientNotFoundException("Patient with id [] not found.", patientId);
        }
        return consultations
                .stream()
                .map(this::map)
                .toList();
    }

    public ConsultationResponseDTO map(Consultation consultation){
        return ConsultationResponseDTO.builder()
                .id(consultation.getId())
                .consultationCode(consultation.getConsultationCode())
                .patientId(consultation.getPatientId())
                .appointmentId(consultation.getAppointmentId())
                .doctorId(consultation.getDoctorId())
                .symptoms(consultation.getSymptoms())
                .diagnosis(consultation.getDiagnosis())
                .prescription(consultation.getPrescription())
                .notes(consultation.getNotes())
                .consultationDate(consultation.getConsultationDate())
                .build();
    }

    private void validatePatient(Long patientId){
        try {
            patientClient.getPatientById(patientId);
        }catch (FeignException.NotFound ex){
            throw new PatientNotFoundException("Patient is not found: []", patientId);
        }catch (FeignException ex){
            throw new RuntimeException("Patient Service unavailable");
        }
    }

    private void validateAppointment(Long appointmentId){
        AppointmentResponseDTO appointmentResponseDTO;
        try {
            appointmentResponseDTO = appointmentClient.getAppointmentDetail(appointmentId);
        }catch (RuntimeException ex){
            throw new AppointmentNotFoundException("Appointment id not found: []", appointmentId);
        }

        if (!"BOOKED".equals(appointmentResponseDTO.getStatus())){
            throw new RuntimeException("Appointment is not in BOOKED state");
        }

    }

    private void validateDoctor(Long doctorId){
        try {
            doctorClient.getDoctorById(doctorId);
        }catch (RuntimeException e){
            throw new DoctorNotFoundException("Doctor with id [] not found.", doctorId);
        }
    }


}

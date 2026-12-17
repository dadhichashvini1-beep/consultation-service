package org.pm.consultationservice.repository;

import org.pm.consultationservice.model.Consultation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ConsultationRepository extends JpaRepository<Consultation, Long> {

    @Query(value = "select nextval('consultation_code_seq')", nativeQuery = true)
    Long getNextConsultationSequence();

    Optional<Consultation> findByAppointmentId(Long appointmentId);

    List<Consultation> findByPatientId(Long patientId);
}

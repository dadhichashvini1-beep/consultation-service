package org.pm.consultationservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.pm.consultationservice.DTO.ConsultationRequestDTO;
import org.pm.consultationservice.DTO.ConsultationResponseDTO;
import org.pm.consultationservice.service.ConsultationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cunsultations")
@RequiredArgsConstructor
public class ConsultationController {

    private final ConsultationService consultationService;

    @PostMapping
    public ResponseEntity<ConsultationResponseDTO> createConsultation(@Valid @RequestBody ConsultationRequestDTO request){
        ConsultationResponseDTO consultationResponseDTO = consultationService.createConsultation(request);
        return ResponseEntity.ok().body(consultationResponseDTO);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ConsultationResponseDTO> getConsultation(@PathVariable Long id){
        ConsultationResponseDTO consultationResponseDTO = consultationService.getConsultation(id);
        return ResponseEntity.ok().body(consultationResponseDTO);
    }

    @GetMapping("/consulation-details-by-patient-id/{patientId}")
    public ResponseEntity<List<ConsultationResponseDTO>> getConsultationsByPatientId(@PathVariable Long patientId){
        List<ConsultationResponseDTO> consultationResponseDTOS = consultationService.getConsultationsByPatientId(patientId);
        return ResponseEntity.ok().body(consultationResponseDTOS);
    }
}

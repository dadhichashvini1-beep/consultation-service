package org.pm.consultationservice.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class ConsultationResponseDTO {

    private Long id;
    private String consultationCode;
    private Long patientId;
    private Long doctorId;
    private Long appointmentId;
    private String symptoms;
    private String diagnosis;
    private String prescription;
    private String notes;
    private LocalDateTime consultationDate;
}

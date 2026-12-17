package org.pm.consultationservice.DTO;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConsultationRequestDTO {

    @NotNull(message = "Patient id is required")
    private Long patientId;

    @NotNull(message = "Doctor id is required")
    private Long doctorId;

    @NotNull(message = "appointment id is required")
    private Long appointmentId;

    @NotBlank
    private String symptoms;

    @NotBlank
    private String diagnosis;

    @NotBlank
    private String prescription;

    private String notes;
}

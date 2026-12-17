package org.pm.consultationservice.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AppointmentResponseDTO {

    private  Long id;
    private String appointmentCode;
    private Long patientId;
    private Long doctorId;
    private String status;
}

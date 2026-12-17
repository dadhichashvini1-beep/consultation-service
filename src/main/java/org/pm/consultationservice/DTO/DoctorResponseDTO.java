package org.pm.consultationservice.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DoctorResponseDTO {

    private  Long id;
    private String doctorCode;
    private String fullName;
    private String specialization;
}

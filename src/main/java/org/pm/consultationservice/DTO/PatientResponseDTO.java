package org.pm.consultationservice.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PatientResponseDTO {

    private Long id;
    private String patientCode;
    private String firstName;
    private String lastName;
}

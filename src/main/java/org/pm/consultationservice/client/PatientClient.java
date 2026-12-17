package org.pm.consultationservice.client;

import org.pm.consultationservice.DTO.PatientResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(value = "patient-service", url = "http://localhost:8081")
public interface PatientClient {

    @GetMapping("/patients/{id}")
    public PatientResponseDTO getPatientById(@PathVariable Long id);


}

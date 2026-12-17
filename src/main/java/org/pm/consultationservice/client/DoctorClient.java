package org.pm.consultationservice.client;

import org.pm.consultationservice.DTO.DoctorResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "doctor-service", url = "http://localhost:8083")
public interface DoctorClient {

    @GetMapping("/doctors/doctor-by-id/{id}")
    public DoctorResponseDTO getDoctorById(@PathVariable Long id);
}

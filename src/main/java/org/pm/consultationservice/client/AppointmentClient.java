package org.pm.consultationservice.client;

import org.pm.consultationservice.DTO.AppointmentResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "appointment-service", url = "http://localhost:8082")
public interface AppointmentClient {

    @GetMapping("/appointments/appointment-detail/{id}")
    public AppointmentResponseDTO getAppointmentDetail(@PathVariable Long id);

    @PatchMapping("/appointments/{id}/status")
    public AppointmentResponseDTO updateStatus(@PathVariable Long id, @RequestParam String status);
}

package net.achbani.appointmentservice.client;

import net.achbani.appointmentservice.DTO.AppointmentDTO;
import net.achbani.appointmentservice.fallback.PatientClientFallback;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "patient-service", fallback = PatientClientFallback.class)
public interface PatientClient {
    @GetMapping("/api/patients/{id}")
    AppointmentDTO.PatientInfo getPatientById(@PathVariable Long id);

    @GetMapping("/api/patients/{id}/exixts")
    Boolean existsById(@PathVariable Long id);
}

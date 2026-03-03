package net.achbani.medicalrecordservice.client;

import net.achbani.medicalrecordservice.DTO.MedicalRecordDTO;
import net.achbani.medicalrecordservice.fallback.PatientClientFallback;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "patient-service",fallback = PatientClientFallback.class)
public interface PatientClient {
    @GetMapping("/api/patients/{id}")
    MedicalRecordDTO.PatientInfo getPatientById(@PathVariable Long id);

    @GetMapping("/api/patients/{id}/exists")
    Boolean existsById(@PathVariable Long id);
}

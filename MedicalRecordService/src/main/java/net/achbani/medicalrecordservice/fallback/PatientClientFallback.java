package net.achbani.medicalrecordservice.fallback;

import net.achbani.medicalrecordservice.DTO.MedicalRecordDTO;
import net.achbani.medicalrecordservice.client.PatientClient;
import net.achbani.medicalrecordservice.repository.DiagnosticRepository;
import org.springframework.stereotype.Component;

@Component
public class PatientClientFallback implements PatientClient {
    @Override
    public MedicalRecordDTO.PatientInfo getPatientById(Long id) {
        return new MedicalRecordDTO.PatientInfo(id, "Service indisponible", "N/A", "N/A");
    }

    @Override
    public Boolean existsById(Long id) {
        return true;
    }
}

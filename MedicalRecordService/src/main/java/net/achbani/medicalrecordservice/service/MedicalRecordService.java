package net.achbani.medicalrecordservice.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import net.achbani.medicalrecordservice.DTO.DiagnosticDTO;
import net.achbani.medicalrecordservice.DTO.MedicalRecordDTO;
import net.achbani.medicalrecordservice.client.PatientClient;
import net.achbani.medicalrecordservice.entity.Diagnostic;
import net.achbani.medicalrecordservice.entity.MedicalRecord;
import net.achbani.medicalrecordservice.repository.DiagnosticRepository;
import net.achbani.medicalrecordservice.repository.MedicalRecordRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MedicalRecordService {
    private final MedicalRecordRepository medicalRecordRepository;
    private final DiagnosticRepository diagnosticRepository;
    private final PatientClient patientClient;

    @CircuitBreaker(name = "patient-service", fallbackMethod = "createRecordFallback")
    public MedicalRecordDTO createMedicalRecord(MedicalRecordDTO dto) {
        Boolean exists = patientClient.existsById(dto.getPatientId());
        if (Boolean.FALSE.equals(exists)) {
            throw new RuntimeException("Patient non trouvé avec l'id: " + dto.getPatientId());
        }
        if (medicalRecordRepository.findByPatientId(dto.getPatientId()).isPresent()) {
            throw new RuntimeException("Un dossier médical existe déjà pour le patient: " + dto.getPatientId());
        }
        MedicalRecord record = new MedicalRecord();
        record.setPatientId(dto.getPatientId());
        record.setGroupeSanguin(dto.getGroupeSanguin());
        record.setAntecedentsMedicaux(dto.getAntecedentsMedicaux());
        record.setDateCreation(LocalDate.now());
        MedicalRecord saved = medicalRecordRepository.save(record);
        return enrichWithPatientInfo(toDTO(saved));
    }

    public MedicalRecordDTO createRecordFallback(MedicalRecordDTO dto, Exception e) {
        MedicalRecord record = new MedicalRecord();
        record.setPatientId(dto.getPatientId());
        record.setGroupeSanguin(dto.getGroupeSanguin());
        record.setAntecedentsMedicaux(dto.getAntecedentsMedicaux());
        record.setDateCreation(LocalDate.now());
        return toDTO(medicalRecordRepository.save(record));
    }
    @Transactional(readOnly = true)
    public MedicalRecordDTO getMedicalRecordByPatient(Long patientId) {
        MedicalRecord record = medicalRecordRepository.findByPatientId(patientId)
                .orElseThrow(() -> new RuntimeException("Dossier médical non trouvé pour le patient: " + patientId));
        //return enrichWithPatientInfo(toDTO(record));
        return toDTO(record);
    }
    @Transactional(readOnly = true)
    public MedicalRecordDTO getMedicalRecordById(Long id) {
        MedicalRecord record = medicalRecordRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Le dossier n'existe pas"));
        MedicalRecordDTO dto = toDTO(record);
        try {
            return enrichWithPatientInfo(dto);
        } catch (Exception e) {
            dto.setPatient(new MedicalRecordDTO.PatientInfo(dto.getPatientId(), "Nom Indisponible", "N/A", "N/A"));
            return dto;
            //return enrichWithPatientInfo(toDTO(record));
        }
    }

    public DiagnosticDTO addDiagnostic(Long recordId, DiagnosticDTO dto) {
        MedicalRecord record = medicalRecordRepository.findById(recordId)
                .orElseThrow(() -> new RuntimeException("Dossier médical non trouvé avec l'id: " + recordId));
        Diagnostic diagnostic = new Diagnostic();
        diagnostic.setMedicalRecord(record);
        diagnostic.setDescription(dto.getDescription());
        diagnostic.setTraitement(dto.getTraitement());
        diagnostic.setDateDiagnostic(dto.getDateDiagnostic() != null ? dto.getDateDiagnostic() : LocalDate.now());
        diagnostic.setMedecin(dto.getMedecin());
        Diagnostic saved = diagnosticRepository.save(diagnostic);
        return toDiagnosticDTO(saved);
    }
    public List<MedicalRecordDTO> getAllMedicalRecords() {
        return medicalRecordRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<DiagnosticDTO> getDiagnosticsByRecord(Long recordId) {
        return diagnosticRepository.findByMedicalRecordId(recordId).stream()
                .map(this::toDiagnosticDTO)
                .collect(Collectors.toList());
    }

    private MedicalRecordDTO enrichWithPatientInfo(MedicalRecordDTO dto) {
        try {
            MedicalRecordDTO.PatientInfo patientInfo = patientClient.getPatientById(dto.getPatientId());
            dto.setPatient(patientInfo);
        } catch (Exception e) {
            dto.setPatient(new MedicalRecordDTO.PatientInfo(dto.getPatientId(), "N/A", "N/A", "N/A"));
        }
        return dto;
    }

    private MedicalRecordDTO toDTO(MedicalRecord record) {
        return MedicalRecordDTO.builder()
                .id(record.getId())
                .patientId(record.getPatientId())
                .groupeSanguin(record.getGroupeSanguin())
                .antecedentsMedicaux(record.getAntecedentsMedicaux())
                .dateCreation(record.getDateCreation())
                .diagnostics(record.getDiagnostics() != null ?
                        record.getDiagnostics().stream().map(this::toDiagnosticDTO)
                                .collect(Collectors.toList()) : null)
                .build();
    }

    private DiagnosticDTO toDiagnosticDTO(Diagnostic d) {
        DiagnosticDTO dto = new DiagnosticDTO();
        dto.setId(d.getId());
        if (d.getMedicalRecord() != null) {
            dto.setMedicalRecordId(d.getMedicalRecord().getId());
        }
        dto.setDescription(d.getDescription());
        dto.setTraitement(d.getTraitement());
        dto.setDateDiagnostic(d.getDateDiagnostic());
        dto.setMedecin(d.getMedecin());
        return dto;
    }
}

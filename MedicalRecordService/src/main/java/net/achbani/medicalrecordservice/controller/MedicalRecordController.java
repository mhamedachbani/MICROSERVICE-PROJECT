package net.achbani.medicalrecordservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import net.achbani.medicalrecordservice.DTO.DiagnosticDTO;
import net.achbani.medicalrecordservice.DTO.MedicalRecordDTO;
import net.achbani.medicalrecordservice.service.MedicalRecordService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medical-records")
@RequiredArgsConstructor
public class MedicalRecordController {
    private final MedicalRecordService medicalRecordService;

    // 1. Endpoint de test (Pour éliminer les doutes sur la Gateway)
    @GetMapping("/test")
    public String test() {
        return "Medical Record Service is REACHABLE";
    }

    // 2. Créer un dossier (POST)
    @PostMapping("/create")
    public ResponseEntity<MedicalRecordDTO> createMedicalRecord(@Valid @RequestBody MedicalRecordDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(medicalRecordService.createMedicalRecord(dto));
    }

    // 3. Récupérer par ID du dossier (GET)
    // Contrainte [0-9]+ pour éviter les erreurs de conversion (favicon, etc.)
    @GetMapping("/get/{id:[0-9]+}")
    public ResponseEntity<MedicalRecordDTO> getMedicalRecordById(@PathVariable Long id) {
        return ResponseEntity.ok(medicalRecordService.getMedicalRecordById(id));
    }


    // 4. Récupérer par ID du Patient (GET)
    // Chemin explicite /patient/ pour éviter le conflit avec /{id}
    @GetMapping("/patient/{patientId:[0-9]+}")
    public ResponseEntity<MedicalRecordDTO> getMedicalRecordByPatient(@PathVariable Long patientId) {
        return ResponseEntity.ok(medicalRecordService.getMedicalRecordByPatient(patientId));
    }

    // 5. Diagnostics (POST)
    @PostMapping("/{recordId:[0-9]+}/diagnostics")
    public ResponseEntity<DiagnosticDTO> addDiagnostic(
            @PathVariable Long recordId,
            @Valid @RequestBody DiagnosticDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(medicalRecordService.addDiagnostic(recordId, dto));
    }

    // 6. Diagnostics (GET)
    @GetMapping("/{recordId:[0-9]+}/diagnostics")
    public ResponseEntity<List<DiagnosticDTO>> getDiagnostics(@PathVariable Long recordId) {
        return ResponseEntity.ok(medicalRecordService.getDiagnosticsByRecord(recordId));
    }
}
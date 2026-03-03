package net.achbani.patientservice.controller;

import net.achbani.patientservice.entities.Patient;
import net.achbani.patientservice.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {
    @Autowired
    private PatientRepository patientRepository;
    @PostMapping
    public Patient createPatient(@RequestBody Patient patient) {
        return patientRepository.save(patient);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Patient> getPatients(@PathVariable Long id) {
        try {
            // Simule une attente de 5 secondes
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return patientRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @GetMapping
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }
    @PutMapping("/{id}")
    public ResponseEntity<Patient> updatePatient(@PathVariable Long id, @RequestBody Patient update) {
        return patientRepository.findById(id).map(patient ->
        {
            patient.setNom(update.getNom());
            patient.setPrenom(update.getPrenom());
            patient.setDateNaissance(update.getDateNaissance());
            patient.setContact(update.getContact());
            return ResponseEntity.ok(patientRepository.save(patient));
        }
            ).orElse(ResponseEntity.notFound().build());
    }
}

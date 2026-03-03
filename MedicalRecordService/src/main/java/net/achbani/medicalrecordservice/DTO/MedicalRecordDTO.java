package net.achbani.medicalrecordservice.DTO;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.util.List;
@Getter
@Setter@Builder
@NoArgsConstructor@AllArgsConstructor
public class MedicalRecordDTO {
    private Long id;

    @NotNull(message = "L'ID du patient est obligatoire")
    private Long patientId;
    private String groupeSanguin;
    private String antecedentsMedicaux;
    private LocalDate dateCreation;
    private List<DiagnosticDTO> diagnostics;
    private PatientInfo patient;



    @Getter @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PatientInfo {
        private Long id;
        private String nom;
        private String prenom;
        private String contact;
    }
}

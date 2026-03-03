package net.achbani.medicalrecordservice.DTO;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
@Getter@Setter@NoArgsConstructor@AllArgsConstructor
public class DiagnosticDTO {
    private Long id;

    @NotNull
    private Long medicalRecordId;

    @NotBlank(message = "La description est obligatoire")
    private String description;

    private String traitement;
    private LocalDate dateDiagnostic;
    private String medecin;


}

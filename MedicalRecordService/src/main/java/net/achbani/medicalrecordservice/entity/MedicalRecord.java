package net.achbani.medicalrecordservice.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter@Builder
@Setter@AllArgsConstructor@NoArgsConstructor
public class MedicalRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotNull(message = "L'ID du patient est obligatoire")
    @Column(name = "patient_id", nullable = false, unique = true)
    private Long patientId;
    @Column(name = "groupe_sanguin")
    private String groupeSanguin;

    @Column(name = "allergies")
    private String allergies;

    @Column(name = "antecedents_medicaux", columnDefinition = "TEXT")
    private String antecedentsMedicaux;

    @Column(name = "date_creation", nullable = false)
    private LocalDate dateCreation = LocalDate.now();

    @OneToMany(mappedBy = "medicalRecord", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Diagnostic> diagnostics = new ArrayList<>();
}

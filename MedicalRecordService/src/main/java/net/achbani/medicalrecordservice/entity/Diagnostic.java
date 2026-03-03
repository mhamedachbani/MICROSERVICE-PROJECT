package net.achbani.medicalrecordservice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Getter@Builder
@Setter@AllArgsConstructor@NoArgsConstructor
public class Diagnostic {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinTable(name = "diagnostic_medical_records"
    )

    private MedicalRecord medicalRecord;

    @Column(name = "description", columnDefinition = "text")
    private String description;

    @Column(name = "traitement", columnDefinition = "text")
    private String traitement;

    @Column(name = "date_diagnostic", nullable = false)
    private LocalDate dateDiagnostic = LocalDate.now();

    @Column(name = "medecin traitent")
    private String medecin;
}

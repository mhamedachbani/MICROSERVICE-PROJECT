package net.achbani.appointmentservice.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;
@Entity
@Getter @Setter @AllArgsConstructor@NoArgsConstructor
public class Appointment {
    @Id
    @GeneratedValue
    private Long id;
    private Long patientId;
    private LocalDate appointmentDate;
    private String motif;
    private Status status;
    private String medecin;
    public enum Status {
        Planifie, Confirme, Annuele, Termine
    }
}

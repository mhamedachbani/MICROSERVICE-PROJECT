package net.achbani.appointmentservice.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.validation.constraints.NotNull;
import net.achbani.appointmentservice.entities.Appointment;

import java.time.LocalDateTime;

@Getter@Setter@NoArgsConstructor@AllArgsConstructor
public class AppointmentDTO {
    private Long id;
    @NotNull(message = "Id dt patient est obligatoire")
    private Long patientId;
    @NotNull(message = "la date du rendez-vous est obligatoire")
    private LocalDateTime appointmentDate;
    private String motif;
    private Appointment.Status status;
    private String medecin;
    private PatientInfo patient;

    @Getter@Setter@NoArgsConstructor@AllArgsConstructor
    public static class PatientInfo{
        private Long id;
        private String nom;
        private String prenom;
        private String contact;
    }
}

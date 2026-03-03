package net.achbani.appointmentservice.repository;

import net.achbani.appointmentservice.entities.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;

@RepositoryRestResource
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
List<Appointment> findByPatientId(Long patientId);
}

package net.achbani.appointmentservice.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import net.achbani.appointmentservice.DTO.AppointmentDTO;
import net.achbani.appointmentservice.client.PatientClient;
import net.achbani.appointmentservice.entities.Appointment;
import net.achbani.appointmentservice.repository.AppointmentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientClient patientClient;

    @CircuitBreaker(name = "patient-service", fallbackMethod = "getAllAppointmentFallback")
    @Retry(name = "patient-service")
    public List<AppointmentDTO> getAllAppointments() {
        return appointmentRepository.findAll().stream()
                .map(this::enrichWithPatientInfo)
                .collect(Collectors.toList());
    }
    public List<AppointmentDTO> getAllAppointmentFallback(Exception e) {
        return appointmentRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    @CircuitBreaker(name = "patient-service", fallbackMethod = "getAppointmentByPatientFallback")
    public List<AppointmentDTO> getAppointmentByPatient(Long patientId) {
        return appointmentRepository.findByPatientId(patientId).stream()
                .map(this::enrichWithPatientInfo)
                .collect(Collectors.toList());
    }
    public List<AppointmentDTO> getAppointmentByPatientFallback(Long patientId, Exception e) {
        return appointmentRepository.findByPatientId(patientId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    public AppointmentDTO getAppointmentById(Long id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rendez-vous n'est pas trouve aved ID: " +id));
        return enrichWithPatientInfo(appointment);
    }
    @CircuitBreaker(name = "patient-service", fallbackMethod = "createAppointmentFallback")
    public AppointmentDTO createAppointment(AppointmentDTO dto) {
        Boolean exists = patientClient.existsById(dto.getPatientId());
        if (Boolean.FALSE.equals(exists)) {
            throw new RuntimeException("patient introvable avec ID: " + dto.getPatientId());
        }
        Appointment appointment = toEntity(dto);
        Appointment saved = appointmentRepository.save(appointment);
        return enrichWithPatientInfo(saved);
    }
    public AppointmentDTO createAppointmentFallback(AppointmentDTO dto, Exception e) {
        Appointment appointment = toEntity(dto);
        Appointment saved = appointmentRepository.save(appointment);
        return toDTO(saved);
    }
    public AppointmentDTO updateStatus(Long id, Appointment.Status status) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() ->new RuntimeException("Rendez-vous introuvable avec ID: " + id));
        appointment.setStatus(status);
        return toDTO(appointmentRepository.save(appointment));
    }
    private AppointmentDTO enrichWithPatientInfo(Appointment appointment) {
        AppointmentDTO dto = toDTO(appointment);
        try {
            AppointmentDTO.PatientInfo patientInfo = patientClient.getPatientById(appointment.getPatientId());
            dto.setPatient(patientInfo);
        } catch (Exception e) {
            dto.setPatient(new AppointmentDTO.PatientInfo(appointment.getPatientId(), "N/A", "N/A", "N/A"));
        }
        return dto;
    }
    private AppointmentDTO toDTO(Appointment appointment) {
        AppointmentDTO dto = new AppointmentDTO();
        dto.setId(appointment.getId());
        dto.setPatientId(appointment.getPatientId());
        dto.setAppointmentDate(appointment.getAppointmentDate().atStartOfDay());
        dto.setMotif(appointment.getMotif());
        dto.setStatus(appointment.getStatus());
        dto.setMedecin(appointment.getMedecin());
        return dto;
    }
    private Appointment toEntity(AppointmentDTO dto) {
        Appointment appointment = new Appointment();
        appointment.setPatientId(dto.getPatientId());
        appointment.setAppointmentDate(LocalDate.from(dto.getAppointmentDate()));
        appointment.setMotif(dto.getMotif());
        appointment.setStatus(dto.getStatus());
        appointment.setMedecin(dto.getMedecin());
        return appointment;
    }
}

package net.achbani.appointmentservice.fallback;

import net.achbani.appointmentservice.DTO.AppointmentDTO;
import net.achbani.appointmentservice.client.PatientClient;
import org.springframework.stereotype.Component;

@Component
public class PatientClientFallback implements PatientClient {
    @Override
    public AppointmentDTO.PatientInfo getPatientById(Long id){
        return new AppointmentDTO.PatientInfo(id,"service indisponible","N/A","N/A");
    }
    @Override
    public Boolean existsById(Long id){
        return true;
    }
}

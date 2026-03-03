package net.achbani.medicalrecordservice;

import net.achbani.medicalrecordservice.entity.MedicalRecord;
import net.achbani.medicalrecordservice.repository.MedicalRecordRepository;
import net.achbani.medicalrecordservice.service.MedicalRecordService;
import org.modelmapper.ModelMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;

@SpringBootApplication
public class MedicalRecordServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(MedicalRecordServiceApplication.class, args);
    }
    @Bean
    CommandLineRunner start(MedicalRecordRepository medicalRecordRepository) {
        return args -> {
            medicalRecordRepository.save(MedicalRecord.builder()
                    .patientId(1L)
                    .groupeSanguin("A+")
                    .allergies("Pollen, Pénicilline")
                    .antecedentsMedicaux("Fracture fémur (2020)")
                    .dateCreation(LocalDate.now())
                    .build());

            medicalRecordRepository.save(MedicalRecord.builder()
                    .patientId( 2L)
                    .groupeSanguin("O-")
                    .allergies("Aucune")
                    .antecedentsMedicaux("Diabète Type 2")
                    .dateCreation(LocalDate.of(2025, 12, 10))
                    .build());


        };
    }
}

package net.achbani.medicalrecordservice.repository;

import net.achbani.medicalrecordservice.entity.Diagnostic;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;

@RepositoryRestResource
public interface DiagnosticRepository extends JpaRepository<Diagnostic, Long> {
List<Diagnostic> findByMedicalRecordId(Long medicalRecord);
}

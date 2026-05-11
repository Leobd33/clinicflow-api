package com.clinicflow.clinicflow.service;

import com.clinicflow.clinicflow.domain.Patient;
import com.clinicflow.clinicflow.dto.PatientRequestDTO;
import com.clinicflow.clinicflow.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    public Patient create(PatientRequestDTO dto) {
        if (patientRepository.existsByEmail(dto.email())) {
            throw new RuntimeException("Email already registered");
        }

        Patient patient = new Patient();
        patient.setName(dto.name());
        patient.setEmail(dto.email());
        patient.setPhone(dto.phone());
        patient.setBirthDate(dto.birthDate());

        return patientRepository.save(patient);
    }

    public List<Patient> findAll() {
        return patientRepository.findAll();
    }

    public Patient findById(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
    }

    public void delete(Long id) {
        Patient patient = findById(id);
        patientRepository.delete(patient);
    }
}
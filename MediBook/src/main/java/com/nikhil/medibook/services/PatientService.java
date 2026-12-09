
package com.nikhil.medibook.services;

import com.nikhil.medibook.exception.ResourceNotFoundException;
import com.nikhil.medibook.model.Patient;
import com.nikhil.medibook.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public List<Patient> getAllPatient() {
        return patientRepository.findAll();
    }

    public Patient getPatientById(int id) {
        return patientRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Patient not found with id: " + id
                        ));
    }

    public Patient addPatient(Patient patient) {
        return patientRepository.save(patient);
    }

    public Patient updatePatient(int id, Patient patient) {
        Patient existing = getPatientById(id);

        existing.setName(patient.getName());
        existing.setAddress(patient.getAddress());
        existing.setEmail(patient.getEmail());
        existing.setMobile(patient.getMobile());

        return patientRepository.save(existing);
    }

    public void deletePatient(int id) {
        if (!patientRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Patient not found with id: " + id
            );
        }

        patientRepository.deleteById(id);
    }
}

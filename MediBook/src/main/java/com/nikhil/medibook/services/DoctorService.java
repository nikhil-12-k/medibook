package com.nikhil.medibook.services;

import com.nikhil.medibook.exception.ResourceNotFoundException;
import com.nikhil.medibook.model.Doctor;
import com.nikhil.medibook.model.DoctorStatus;
import com.nikhil.medibook.repository.DoctorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    public Doctor getDoctorById(int id) {
        return doctorRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Doctor not found with id: " + id
                        ));
    }

    public Doctor addDoctor(Doctor doctor) {

        if (doctor.getStatus() == null) {
            doctor.setStatus(DoctorStatus.AVAILABLE);
        }

        return doctorRepository.save(doctor);
    }

    public Doctor updateDoctor(int id, Doctor doctor) {

        Doctor existing = getDoctorById(id);

        existing.setName(doctor.getName());
        existing.setSpecialization(doctor.getSpecialization());

        if (doctor.getStatus() != null) {
            existing.setStatus(doctor.getStatus());
        }

        return doctorRepository.save(existing);
    }

    public void deleteDoctor(int id) {

        if (!doctorRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Doctor not found with id: " + id
            );
        }

        doctorRepository.deleteById(id);
    }
}
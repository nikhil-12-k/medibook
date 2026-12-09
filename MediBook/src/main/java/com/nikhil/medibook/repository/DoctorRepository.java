package com.nikhil.medibook.repository;

import com.nikhil.medibook.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Integer> {
}

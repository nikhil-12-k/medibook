package com.nikhil.medibook.repository;

import com.nikhil.medibook.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository <Patient, Integer> {

}

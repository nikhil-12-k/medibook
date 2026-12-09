package com.nikhil.medibook.repository;

import com.nikhil.medibook.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Integer> {
}
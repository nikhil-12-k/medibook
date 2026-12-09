
package com.nikhil.medibook.services;

import com.nikhil.medibook.exception.ResourceNotFoundException;
import com.nikhil.medibook.model.Appointment;
import com.nikhil.medibook.model.Doctor;
import com.nikhil.medibook.model.DoctorStatus;
import com.nikhil.medibook.repository.AppointmentRepository;
import com.nikhil.medibook.repository.DoctorRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;

    public AppointmentService(
            AppointmentRepository appointmentRepository,
            DoctorRepository doctorRepository) {

        this.appointmentRepository = appointmentRepository;
        this.doctorRepository = doctorRepository;
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    public Appointment getAppointmentById(int id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Appointment not found with id: " + id
                        ));
    }

    public Appointment addAppointment(Appointment appointment) {

        validateDoctorAvailability(appointment.getDoctorId());

        return appointmentRepository.save(appointment);
    }


    public Appointment updateAppointment(
            int id, Appointment appointment) {

        Appointment existing = getAppointmentById(id);

        validateDoctorAvailability(appointment.getDoctorId());

        existing.setPatientId(appointment.getPatientId());
        existing.setDoctorId(appointment.getDoctorId());
        existing.setAppointmentDate(appointment.getAppointmentDate());
        existing.setAppointmentTime(appointment.getAppointmentTime());
        existing.setStatus(appointment.getStatus());

        return appointmentRepository.save(existing);
    }

    private void validateDoctorAvailability(Integer doctorId) {

        if (doctorId == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Doctor ID is required"
            );
        }

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Doctor not found with id: " + doctorId
                        ));

        if (doctor.getStatus() != DoctorStatus.AVAILABLE) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Appointment cannot be booked. Doctor "
                            + doctor.getName()
                            + " is currently "
                            + doctor.getStatus()
            );
        }
    }

    public void deleteAppointment(int id) {

        if (!appointmentRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Appointment not found with id: " + id
            );
        }

        appointmentRepository.deleteById(id);
    }
}

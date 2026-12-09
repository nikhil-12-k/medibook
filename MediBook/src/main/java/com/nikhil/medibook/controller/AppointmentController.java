package com.nikhil.medibook.controller;

import com.nikhil.medibook.model.Appointment;
import com.nikhil.medibook.model.Response;
import com.nikhil.medibook.services.AppointmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @GetMapping("/api/appointments")
    public ResponseEntity<Response<List<Appointment>>> getAllAppointments() {

        List<Appointment> appointments =
                appointmentService.getAllAppointments();

        Response<List<Appointment>> response = new Response<>(
                200,
                "Appointments fetched successfully",
                appointments
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/api/appointments/{id}")
    public ResponseEntity<Response<Appointment>> getAppointmentById(
            @PathVariable int id) {

        Appointment appointment =
                appointmentService.getAppointmentById(id);

        Response<Appointment> response = new Response<>(
                200,
                "Appointment fetched successfully",
                appointment
        );

        return ResponseEntity.ok(response);
    }

    @PostMapping("/api/appointments")
    public ResponseEntity<Response<Appointment>> addAppointment(
            @RequestBody Appointment appointment) {

        Appointment savedAppointment =
                appointmentService.addAppointment(appointment);

        Response<Appointment> response = new Response<>(
                201,
                "Appointment added successfully",
                savedAppointment
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PutMapping("/api/appointments/{id}")
    public ResponseEntity<Response<Appointment>> updateAppointment(
            @PathVariable int id,
            @RequestBody Appointment appointment) {

        Appointment updatedAppointment =
                appointmentService.updateAppointment(id, appointment);

        Response<Appointment> response = new Response<>(
                200,
                "Appointment updated successfully",
                updatedAppointment
        );

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/api/appointments/{id}")
    public ResponseEntity<Response<Void>> deleteAppointment(
            @PathVariable int id) {

        appointmentService.deleteAppointment(id);

        Response<Void> response = new Response<>(
                200,
                "Appointment deleted successfully",
                null
        );

        return ResponseEntity.ok(response);
    }
}
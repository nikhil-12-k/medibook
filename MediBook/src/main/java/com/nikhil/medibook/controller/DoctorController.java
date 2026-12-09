package com.nikhil.medibook.controller;

import com.nikhil.medibook.model.Doctor;
import com.nikhil.medibook.model.Response;
import com.nikhil.medibook.services.DoctorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @GetMapping("/api/doctors")
    public ResponseEntity<Response<List<Doctor>>> getAllDoctors() {

        List<Doctor> doctors = doctorService.getAllDoctors();

        Response<List<Doctor>> response = new Response<>(
                200,
                "Doctors fetched successfully",
                doctors
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/api/doctors/{id}")
    public ResponseEntity<Response<Doctor>> getDoctorById(
            @PathVariable int id) {

        Doctor doctor = doctorService.getDoctorById(id);

        Response<Doctor> response = new Response<>(
                200,
                "Doctor fetched successfully",
                doctor
        );

        return ResponseEntity.ok(response);
    }

    @PostMapping("/api/doctors")
    public ResponseEntity<Response<Doctor>> addDoctor(
            @RequestBody Doctor doctor) {

        Doctor savedDoctor = doctorService.addDoctor(doctor);

        Response<Doctor> response = new Response<>(
                201,
                "Doctor added successfully",
                savedDoctor
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PutMapping("/api/doctors/{id}")
    public ResponseEntity<Response<Doctor>> updateDoctor(
            @PathVariable int id,
            @RequestBody Doctor doctor) {

        Doctor updatedDoctor =
                doctorService.updateDoctor(id, doctor);

        Response<Doctor> response = new Response<>(
                200,
                "Doctor updated successfully",
                updatedDoctor
        );

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/api/doctors/{id}")
    public ResponseEntity<Response<Void>> deleteDoctor(
            @PathVariable int id) {

        doctorService.deleteDoctor(id);

        Response<Void> response = new Response<>(
                200,
                "Doctor deleted successfully",
                null
        );

        return ResponseEntity.ok(response);
    }
}
package com.nikhil.medibook.controller;

import com.nikhil.medibook.model.Patient;
import com.nikhil.medibook.model.Response;
import com.nikhil.medibook.services.PatientService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @GetMapping("/api/patients")
    public ResponseEntity<Response<List<Patient>>> getAllPatients() {

        List<Patient> patients = patientService.getAllPatient();

        Response<List<Patient>> response = new Response<>(
                200,
                "Patients fetched successfully",
                patients
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/api/patients/{id}")
    public ResponseEntity<Response<Patient>> getPatientById(
            @PathVariable int id) {

        Patient patient = patientService.getPatientById(id);

        Response<Patient> response = new Response<>(
                200,
                "Patient fetched successfully",
                patient
        );

        return ResponseEntity.ok(response);
    }

    @PostMapping("/api/patients")
    public ResponseEntity<Response<Patient>> addPatient(
            @RequestBody Patient patient) {

        Patient savedPatient = patientService.addPatient(patient);

        Response<Patient> response = new Response<>(
                201,
                "Patient added successfully",
                savedPatient
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PutMapping("/api/patients/{id}")
    public ResponseEntity<Response<Patient>> updatePatient(
            @PathVariable int id,
            @RequestBody Patient patient) {

        Patient updatedPatient =
                patientService.updatePatient(id, patient);

        Response<Patient> response = new Response<>(
                200,
                "Patient updated successfully",
                updatedPatient
        );

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/api/patients/{id}")
    public ResponseEntity<Response<Void>> deletePatient(
            @PathVariable int id) {

        patientService.deletePatient(id);

        Response<Void> response = new Response<>(
                200,
                "Patient deleted successfully",
                null
        );

        return ResponseEntity.ok(response);
    }
}
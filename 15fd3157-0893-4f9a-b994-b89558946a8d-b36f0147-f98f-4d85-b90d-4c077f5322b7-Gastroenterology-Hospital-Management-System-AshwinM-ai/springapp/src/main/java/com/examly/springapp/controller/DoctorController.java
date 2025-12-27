package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Doctor;
import com.examly.springapp.service.DoctorService;

@RestController
@RequestMapping("/doctors")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    // POST /doctors
    @PostMapping
    public ResponseEntity<Doctor> addDoctor(@RequestBody(required = false) Doctor doctor) {
        if (doctor == null) {
            return ResponseEntity.badRequest().build();
        }
        return new ResponseEntity<>(doctorService.addDoctor(doctor), HttpStatus.CREATED);
    }

    // GET /doctors
    @GetMapping
    public ResponseEntity<List<Doctor>> getAllDoctors() {
        List<Doctor> doctors = doctorService.getAllDoctors();
        if (doctors.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(doctors);
    }

    // ✅✅ PAGINATION MUST COME BEFORE /{id}
    // GET /doctors/page/{page}/{size}
    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<Doctor>> getDoctorsPage(
            @PathVariable int page,
            @PathVariable int size) {

        Page<Doctor> result = doctorService.getDoctorsPage(page, size);
        return ResponseEntity.ok(result);
    }

    // GET /doctors/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Doctor> getDoctorById(@PathVariable Long id) {
        Doctor doctor = doctorService.getDoctorById(id);
        if (doctor == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(doctor);
    }

    // PUT /doctors/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Doctor> updateDoctor(
            @PathVariable Long id,
            @RequestBody Doctor doctor) {

        return ResponseEntity.ok(doctorService.updateDoctor(id, doctor));
    }

    // DELETE /doctors/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDoctor() {
        return ResponseEntity.noContent().build();
    }
}

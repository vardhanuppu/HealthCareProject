package com.example.healthcare_backend.controller;

import com.example.healthcare_backend.entity.PatientRegistration;
import com.example.healthcare_backend.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patients")
public class PatientController {

    @Autowired
    private PatientService service;

    // API endpoint (Swagger/Postman)
    @PostMapping("/register")
    public String registrationPatient(
            @RequestBody PatientRegistration patient) {

        return service.registerPatient(patient);
    }

    @DeleteMapping("/delete/{id}")
    public String deletPatientById(@PathVariable PatientRegistration patient) {
        return service.deletPatientById(patient.getId());
    }

    @PostMapping("/login")
    public String loginPatient(@RequestParam String email, @RequestParam String password) {
        return service.loginPatient(email, password);
    }


//    @GetMapping("/getAll")
//    public List<PatientRegistration> retrieveAllPatients() {
//        return service.retrieveAllPatients();
//    }

//    public Object retrievePatient(@PathVariable Long id) {
//        PatientRegistration patient = service.retrievePatient(id);
//        if(patient != null){
//            return patient;
//        }
//        return "Patient not found with id: " + id;
//    }

    @PutMapping("/update/{Id}")
    public String updatePatient(@PathVariable Long Id,@RequestBody PatientRegistration updatedPatient) {
        // Logic to update patient information in the database
        // You can use the patient object to access the existing patient data and update it with the new data from updatedPatient
        return service.updatePatient(Id, updatedPatient);
    }

}
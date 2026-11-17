package com.example.healthcare_backend.controller;

import com.example.healthcare_backend.entity.DoctorEntity;
import com.example.healthcare_backend.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/doctors")
public class DoctorController {
    @Autowired
    private DoctorService docServe;

    @PostMapping("/register")
    public String docReg(@RequestBody DoctorEntity doc){
        return docServe.saveDoctor(doc);
    }

//    @GetMapping("/all")
//    public List<DoctorEntity> getAllDoctors() {
//        return docServe.getAllDoctors();
//    }

    @GetMapping("/{id}")
    public DoctorEntity getDoctorById(@PathVariable Long id) {
        return docServe.getDoctorById(id);
    }

    @PostMapping("/login")
    public String doctorLogin(@RequestParam String mail, @RequestParam String password) {
        return docServe.doctorLogin(mail, password);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteDoctorById(@PathVariable Long id) {
        return docServe.deleteDoctorbyId(id);
    }

    @PutMapping("/update/{id}")
    public DoctorEntity updateDoctorById(@PathVariable Long id, @RequestBody DoctorEntity doc){
        return docServe.updateDoctor(id, doc);
    }


}

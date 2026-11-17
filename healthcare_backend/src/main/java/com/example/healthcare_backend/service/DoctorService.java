package com.example.healthcare_backend.service;

import com.example.healthcare_backend.entity.DoctorEntity;
import com.example.healthcare_backend.repository.DoctorRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorService {
    @Autowired
    private DoctorRepo doctorRepo;

    public String saveDoctor(DoctorEntity doctor) {
        if (doctorRepo.findByEmail(doctor.getEmail()) != null) {
            return "Email already exists, use different email";
        } else if (doctorRepo.findByPhoneNumber(doctor.getPhoneNumber()) != null) {
            return "Phone number already exists, try different phone number";
        }
        doctorRepo.save(doctor);
        return "Registration Successful";

    }

    public List<DoctorEntity> getAllDoctors() {
        return doctorRepo.findAll();
    }

    public DoctorEntity getDoctorById(Long id) {
        return doctorRepo.findById(id).orElseThrow(()->new RuntimeException("Doctor not found with id: " + id));
    }

    public DoctorEntity updateDoctor(Long id,
                                     DoctorEntity updatedDoctor) {

        Optional<DoctorEntity> optionalDoctor = doctorRepo.findById(id);

        if(optionalDoctor.isPresent()) {
            DoctorEntity existingDoctor = optionalDoctor.get();

            existingDoctor.setDoctorName(updatedDoctor.getDoctorName());
            existingDoctor.setEmail(updatedDoctor.getEmail());
            existingDoctor.setPhoneNumber(updatedDoctor.getPhoneNumber());
            existingDoctor.setSpecialization(updatedDoctor.getSpecialization());

            return doctorRepo.save(existingDoctor);
        }
        throw new RuntimeException("Doctor not found with id: " + id);
    }

    public String doctorLogin(String email, String password) {
        if (doctorRepo.findByEmailAndPassword(email, password) != null) {
            return "Login successful";
        }
        return "Wrong mail id or password";
    }

    public String deleteDoctorbyId(Long id) {
        Optional<DoctorEntity> optionalDoctor = doctorRepo.findById(id);
        if(optionalDoctor.isPresent()) {
            doctorRepo.delete(optionalDoctor.get());
            return "doctor with id: " + id + " deleted successfully";
        }
        return "doctor with id: " + id + " not found, please try again";
    }
}
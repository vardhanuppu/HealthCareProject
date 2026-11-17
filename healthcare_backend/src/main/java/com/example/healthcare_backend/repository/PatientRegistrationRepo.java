package com.example.healthcare_backend.repository;

import com.example.healthcare_backend.entity.PatientRegistration;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRegistrationRepo extends JpaRepository<PatientRegistration, Long> {
//    PatientRegistration findByEmail(String email);
    PatientRegistration findByEmail(String email);
    PatientRegistration findByPhoneNumber(String phoneNumber);
    PatientRegistration findByEmailAndPassword(String email, String password);
    //PatientRegistration updateById(Long id, PatientRegistration patientRegistration);
}

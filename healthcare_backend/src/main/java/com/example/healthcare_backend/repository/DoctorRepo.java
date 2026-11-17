package com.example.healthcare_backend.repository;

import com.example.healthcare_backend.entity.DoctorEntity;
import org.springframework.data.jpa.repository.JpaRepository;


public interface DoctorRepo extends JpaRepository<DoctorEntity, Long>{

    DoctorEntity findByEmail(String email);
    DoctorEntity findByPhoneNumber(String phoneNumber);
    DoctorEntity findByEmailAndPassword(String email, String password);


}

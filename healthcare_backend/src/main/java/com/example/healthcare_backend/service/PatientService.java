package com.example.healthcare_backend.service;

import com.example.healthcare_backend.entity.PatientRegistration;
import com.example.healthcare_backend.repository.PatientRegistrationRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
//this annotation tells spring that this class is a service component and handles the business logic of the application.
public class PatientService {

    @Autowired
    // Spring automatically injects repository object
    private PatientRegistrationRepo patientRepository;

    public String registerPatient(PatientRegistration patient) {

        // Check duplicate email
        if (patientRepository.findByEmail(patient.getEmail()) != null) {

            return "Email already exists,use different email";

        }
        // Check duplicate phone number
        else if (patientRepository.findByPhoneNumber(patient.getPhoneNumber()) != null) {

            return "Phone number already exists, try different phone number";

        }
        // Save new patient
        patientRepository.save(patient);

        return "Registration Successful";
    }

    public String deletPatientById(Long id){
        if(patientRepository.existsById(id)){
            patientRepository.deleteById(id);
            return "Patient with id " + id + " has been deleted.";
        }
        return "Patient with id " + id + " not found.";
    }

    public String loginPatient(String email, String password) {
        PatientRegistration byEmailAndPassword = patientRepository.findByEmailAndPassword(email, password);

        if(byEmailAndPassword != null){
            return "Login successful";
        }
        return "Invalid credintials";
    }

    public List<PatientRegistration> retrieveAllPatients(){
        return patientRepository.findAll();
    }


    public PatientRegistration retrievePatient(Long id){
        Optional<PatientRegistration> byId = patientRepository.findById(id);
        if(byId.isPresent()){
            return byId.get();
        }

        return null;
    }


    public String updatePatient(Long Id, PatientRegistration updatedPatient) {
        Optional<PatientRegistration> byId=patientRepository.findById(Id);
        if(byId.isPresent()){
            PatientRegistration patient = byId.get();

            //updating fields
            patient.setFirstName(updatedPatient.getFirstName());
            patient.setLastName(updatedPatient.getLastName());
            patient.setEmail(updatedPatient.getEmail());
            patient.setPassword(updatedPatient.getPassword());
            patient.setPhoneNumber(updatedPatient.getPhoneNumber());
            patient.setGender(updatedPatient.getGender());
            patient.setDateOfBirth(updatedPatient.getDateOfBirth());
            patient.setAddress(updatedPatient.getAddress());

            //save the updated patient back to database
            patientRepository.save(patient);

            return "Patient with id "+Id+" updated successfully";
        }
        return "Patient with id "+Id+" does not exist";
    }



}

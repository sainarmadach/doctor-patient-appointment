package com.example.Doctor.MVC.Service;

import com.example.Doctor.MVC.Entity.Patient;
import com.example.Doctor.MVC.Repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    private PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public List<Patient> getPatients()
    {
        return patientRepository.findAll();
    }

    public Patient postPatient(Patient patient) {
        return patientRepository.save(patient);
    }

    public void deletePatient(int id) {

        if(!patientRepository.existsById(id))
        {
            throw new RuntimeException("Patient not found with id : "+id);

        }
        patientRepository.deleteById(id);
    }

    public Patient updatePatient(int id,Patient patient) {
        if(!patientRepository.existsById(id))
        {
            throw new RuntimeException("Patient not found with id : "+id);

        }
        patient.setId(id);
        return patientRepository.save(patient);
    }

    public Patient getPatientById(int id) {
        return patientRepository.findById(id).orElse(null);

    }
}

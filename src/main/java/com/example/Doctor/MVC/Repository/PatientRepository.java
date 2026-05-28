package com.example.Doctor.MVC.Repository;

import com.example.Doctor.MVC.Entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient,Integer> {

}

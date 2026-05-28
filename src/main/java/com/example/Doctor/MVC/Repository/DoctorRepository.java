package com.example.Doctor.MVC.Repository;

import com.example.Doctor.MVC.Entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor,Integer> {

}

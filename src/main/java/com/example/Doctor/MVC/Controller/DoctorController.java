package com.example.Doctor.MVC.Controller;

import com.example.Doctor.MVC.Entity.Doctor;
import com.example.Doctor.MVC.Service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @GetMapping("/doctors")
    public List<Doctor> getDoctorss()
    {
        return doctorService.getDoctors();
    }

    @PostMapping("/doctor")
    public Doctor addDoctorr(@RequestBody Doctor doctor){

        return doctorService.addDoctor(doctor);
    }

    @DeleteMapping("/doctor/{id}")
    public void deleteDoctor(@PathVariable int id)
    {
         doctorService.deleteDoctor(id);
    }

    @PutMapping("/doctor")
    public Doctor updateDoctor(@RequestBody Doctor doctor) {
        return doctorService.updateDoctor(doctor);
    }
}

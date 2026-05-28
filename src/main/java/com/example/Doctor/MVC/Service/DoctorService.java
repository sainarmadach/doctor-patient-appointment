package com.example.Doctor.MVC.Service;

import com.example.Doctor.MVC.Entity.Doctor;
import com.example.Doctor.MVC.Repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {
    @Autowired
    private DoctorRepository doctorRepository;

//    public DoctorService(DoctorRepository doctorRepository) {
//        this.doctorRepository = doctorRepository;
//    }


    public Doctor addDoctor(Doctor doctor)
    {
        return doctorRepository.save(doctor);

    }

    public void deleteDoctor(int id)
    {

         doctorRepository.deleteById(id);

    }
    public List<Doctor> getDoctors()
    {
        return doctorRepository.findAll();

    }

    public Doctor updateDoctor(Doctor doctor){
        return doctorRepository.save(doctor);

    }

}

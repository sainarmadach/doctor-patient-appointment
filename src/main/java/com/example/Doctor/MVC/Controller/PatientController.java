package com.example.Doctor.MVC.Controller;

import com.example.Doctor.MVC.Entity.Patient;
import com.example.Doctor.MVC.Service.PatientService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PatientController {

    private PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @GetMapping("/patients")
    public List<Patient> getPatients()
    {
        return patientService.getPatients();
    }

    @GetMapping("/patient/{id}")
    public ResponseEntity<Patient> getPatientById(@PathVariable int id)
    {
        Patient patient= patientService.getPatientById(id);
        if(patient!=null) {
            return new ResponseEntity<>(patient, HttpStatus.OK);
        }else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/patient")
    public Patient postPatient(@RequestBody Patient patient)
    {
        return patientService.postPatient(patient);

    }

    @DeleteMapping("/patient/{id}")
    public String deletePatient(@PathVariable int id){
        patientService.deletePatient(id);
        return "The patient " + id + " is Successfully deleted";

    }

    @PutMapping("/patient/{id}")
    public Patient updatePatient(@PathVariable int id,@RequestBody Patient patient)
    {
        return patientService.updatePatient(id,patient);

    }



}

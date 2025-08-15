package com.example.demo.controller;

import com.example.demo.dto.patientProfile.PatientProfileDto;
import com.example.demo.service.PatientProfileService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/patient-profile")
public class PatientProfileController {
    private final PatientProfileService patientProfileService;

    public PatientProfileController(PatientProfileService patientProfileService) {
        this.patientProfileService = patientProfileService;
    }

    @GetMapping("")
    public ResponseEntity<List<PatientProfileDto>> getPatientProfile() {
        return new ResponseEntity<>(patientProfileService.findAll(), HttpStatus.OK);
    }

    @PostMapping("")
    public ResponseEntity<PatientProfileDto> saveCompanyUser(@RequestBody PatientProfileDto patientProfileDto) {
        return new ResponseEntity<>(patientProfileService.save(patientProfileDto), HttpStatus.ACCEPTED);
    }

}

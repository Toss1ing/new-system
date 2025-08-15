package com.example.demo.controller;

import com.example.demo.dto.patientNote.PatientNoteDto;
import com.example.demo.service.PatientNoteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/patient-note")
public class PatientNoteController {

    private final PatientNoteService patientNoteService;

    public PatientNoteController(PatientNoteService patientNoteService) {
        this.patientNoteService = patientNoteService;
    }

    @GetMapping("")
    public ResponseEntity<List<PatientNoteDto>> findAllPatientNote() {
        return new ResponseEntity<>(patientNoteService.findAll(), HttpStatus.OK);
    }

    @PostMapping("")
    public ResponseEntity<PatientNoteDto> savePatientNote(@RequestBody PatientNoteDto patientNoteDto) {
        return new ResponseEntity<>(patientNoteService.savePatientNote(patientNoteDto), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PatientNoteDto> updatePatientProfile(@PathVariable Long id,
                                                               @RequestBody PatientNoteDto patientProfileDto
    ) {
        return new ResponseEntity<>(patientNoteService.updatePatientNote(id, patientProfileDto), HttpStatus.OK);
    }

}

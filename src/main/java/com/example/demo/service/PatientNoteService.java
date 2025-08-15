package com.example.demo.service;

import com.example.demo.dto.patientNote.PatientNoteDto;
import com.example.demo.model.PatientNote;
import com.example.demo.repository.PatientNoteRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PatientNoteService {

    private final ModelMapper modelMapper;
    private final PatientNoteRepository patientNoteRepository;

    public PatientNoteService(PatientNoteRepository patientNoteRepository, ModelMapper modelMapper) {
        this.patientNoteRepository = patientNoteRepository;
        this.modelMapper = modelMapper;
    }

    public List<PatientNoteDto> findAll() {
        return patientNoteRepository
                .findAll()
                .stream()
                .map(p -> modelMapper.map(p, PatientNoteDto.class))
                .toList();
    }

    public PatientNoteDto savePatientNote(PatientNoteDto dto) {
        PatientNote note = modelMapper.map(dto, PatientNote.class);

        note.setCreatedByUser(dto.getCreatedByUser());
        note.setLastModifiedByUser(dto.getLastModifiedByUser());
        note.setPatient(dto.getPatient());

        note.setLastModifiedDateTime(LocalDateTime.now());
        note.setCreatedDateTime(LocalDateTime.now());

        PatientNote saved = patientNoteRepository.save(note);

        return modelMapper.map(saved, PatientNoteDto.class);
    }

    public PatientNoteDto updatePatientNote(Long id, PatientNoteDto dto) {
        return patientNoteRepository.findById(id)
                .map(existingNote -> {
                    existingNote.setNote(dto.getNote());
                    existingNote.setLastModifiedByUser(dto.getLastModifiedByUser());
                    existingNote.setCreatedByUser(dto.getCreatedByUser());
                    existingNote.setPatient(dto.getPatient());
                    existingNote.setLastModifiedDateTime(LocalDateTime.now());

                    PatientNote updated = patientNoteRepository.save(existingNote);

                    return modelMapper.map(updated, PatientNoteDto.class);
                })
                .orElseThrow(() -> new RuntimeException("PatientNote с id " + id + " не найден"));
    }

}

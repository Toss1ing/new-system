package com.example.demo.service;

import com.example.demo.dto.patientProfile.PatientProfileDto;
import com.example.demo.model.PatientProfile;
import com.example.demo.repository.PatientProfileRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientProfileService {

    private final ModelMapper modelMapper;
    private final PatientProfileRepository patientProfileRepository;

    public PatientProfileService(PatientProfileRepository patientProfileRepository,
                                 ModelMapper modelMapper
    ) {
        this.patientProfileRepository = patientProfileRepository;
        this.modelMapper = modelMapper;
    }

    public List<PatientProfileDto> findAll() {
        return patientProfileRepository.findAll()
                .stream()
                .map(patientProfile -> modelMapper.map(patientProfile, PatientProfileDto.class))
                .toList();
    }

    public PatientProfileDto save(PatientProfileDto patientProfileDto) {
        PatientProfile patientProfile = modelMapper.map(patientProfileDto, PatientProfile.class);
        patientProfileRepository.save(patientProfile);
        return modelMapper.map(patientProfile, PatientProfileDto.class);
    }

}

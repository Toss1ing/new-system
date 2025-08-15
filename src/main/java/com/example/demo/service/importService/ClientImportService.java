package com.example.demo.service.importService;

import com.example.demo.dto.oldClient.OldClientDto;
import com.example.demo.dto.oldNote.OldClientNoteDto;
import com.example.demo.dto.oldNote.OldClientNoteRequestDto;
import com.example.demo.model.CompanyUser;
import com.example.demo.model.PatientNote;
import com.example.demo.model.PatientProfile;
import com.example.demo.repository.CompanyUserRepository;
import com.example.demo.repository.PatientNoteRepository;
import com.example.demo.repository.PatientProfileRepository;
import com.example.demo.service.oldSystemGetDataService.OldSystemClientNoteService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class ClientImportService {

    private final PatientProfileRepository patientProfileRepository;
    private final CompanyUserRepository companyUserRepository;
    private final PatientNoteRepository patientNoteRepository;
    private final OldSystemClientNoteService oldSystemClientNoteService;

    public ClientImportService(OldSystemClientNoteService oldSystemClientNoteService,
                               CompanyUserRepository companyUserRepository,
                               PatientProfileRepository patientProfileRepository,
                               PatientNoteRepository patientNoteRepository
    ) {
        this.oldSystemClientNoteService = oldSystemClientNoteService;
        this.patientProfileRepository = patientProfileRepository;
        this.companyUserRepository = companyUserRepository;
        this.patientNoteRepository = patientNoteRepository;
    }

    @Transactional
    public void processClient(OldClientDto oldClientDto) {
        PatientProfile patientProfile = saveOrGetClient(oldClientDto);

        var notes = oldSystemClientNoteService.getOldSystemNoteData(
                new OldClientNoteRequestDto(oldClientDto.getGuid())
        );

        for (OldClientNoteDto oldClientNoteDto : notes) {
            CompanyUser companyUser = saveOrGetCompanyUser(oldClientNoteDto);
            saveClientNote(oldClientNoteDto, patientProfile, companyUser);
        }
    }

    public PatientProfile saveOrGetClient(OldClientDto oldClientDto) {
        return patientProfileRepository.findByOldClientGuidContaining(oldClientDto.getGuid())
                .orElseGet(() -> {
                    Optional<PatientProfile> existPatientProfile =
                            patientProfileRepository.findFirstByFirstNameAndLastNameAndDob(
                                    oldClientDto.getFirstName(),
                                    oldClientDto.getLastName(),
                                    oldClientDto.getDob()
                            );

                    if (existPatientProfile.isEmpty()) {
                        return patientProfileRepository.save(new PatientProfile(
                                oldClientDto.getFirstName(),
                                oldClientDto.getLastName(),
                                oldClientDto.getDob(),
                                oldClientDto.getGuid(),
                                (short) 200
                        ));
                    } else {
                        PatientProfile patient = existPatientProfile.get();
                        String existingGuids = Optional.ofNullable(patient.getOldClientGuid()).orElse("");

                        Set<String> guids = Arrays.stream(existingGuids.split(","))
                                .filter(s -> !s.isBlank())
                                .collect(Collectors.toCollection(LinkedHashSet::new));
                        guids.add(oldClientDto.getGuid());

                        patient.setOldClientGuid(String.join(",", guids));
                        return patientProfileRepository.save(patient);
                    }
                });
    }

    public CompanyUser saveOrGetCompanyUser(OldClientNoteDto oldClientNoteDto) {
        return companyUserRepository.findByLogin(oldClientNoteDto.getLoggedUser())
                .orElseGet(() -> companyUserRepository.save(new CompanyUser(oldClientNoteDto.getLoggedUser())));
    }

    public void saveClientNote(OldClientNoteDto oldClientNoteDto,
                               PatientProfile patientProfile,
                               CompanyUser companyUser
    ) {
        Optional<PatientNote> patientNote = patientNoteRepository.findByOldGuid(oldClientNoteDto.getGuid());

        if (patientNote.isEmpty()) {
            patientNoteRepository.save(new PatientNote(
                    oldClientNoteDto.getCreatedDateTime(),
                    oldClientNoteDto.getModifiedDateTime(),
                    companyUser,
                    companyUser,
                    oldClientNoteDto.getComment(),
                    oldClientNoteDto.getGuid(),
                    patientProfile
            ));
        } else {
            PatientNote existingNote = patientNote.get();
            if (existingNote.getLastModifiedDateTime().isBefore(oldClientNoteDto.getModifiedDateTime())) {
                existingNote.setNote(oldClientNoteDto.getComment());
                existingNote.setLastModifiedDateTime(oldClientNoteDto.getModifiedDateTime());
                existingNote.setLastModifiedByUser(companyUser);
                patientNoteRepository.save(existingNote);
            }
        }
    }
}

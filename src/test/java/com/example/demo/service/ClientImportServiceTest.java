package com.example.demo.service;

import com.example.demo.dto.oldClient.OldClientDto;
import com.example.demo.dto.oldNote.OldClientNoteDto;
import com.example.demo.dto.oldNote.OldClientNoteRequestDto;
import com.example.demo.model.CompanyUser;
import com.example.demo.model.PatientNote;
import com.example.demo.model.PatientProfile;
import com.example.demo.repository.CompanyUserRepository;
import com.example.demo.repository.PatientNoteRepository;
import com.example.demo.repository.PatientProfileRepository;
import com.example.demo.service.importService.ClientImportService;
import com.example.demo.service.oldSystemGetDataService.OldSystemClientNoteService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;

class ClientImportServiceTest {

    private ClientImportService clientImportService;
    private OldSystemClientNoteService noteService;
    private PatientProfileRepository profileRepository;
    private PatientNoteRepository noteRepository;
    private CompanyUserRepository userRepository;

    @BeforeEach
    void setup() {
        noteService = mock(OldSystemClientNoteService.class);
        profileRepository = mock(PatientProfileRepository.class);
        noteRepository = mock(PatientNoteRepository.class);
        userRepository = mock(CompanyUserRepository.class);

        clientImportService = new ClientImportService(noteService, userRepository, profileRepository, noteRepository);
    }

    @Test
    void testProcessClient_newClient_createsProfileAndNote() {
        OldClientDto client = new OldClientDto();
        client.setGuid("guid-123");
        client.setFirstName("John");
        client.setLastName("Doe");
        client.setDob(LocalDate.of(1990, 1, 1));

        when(profileRepository.findByOldClientGuidContaining("guid-123")).thenReturn(Optional.empty());
        when(profileRepository.findFirstByFirstNameAndLastNameAndDob("John", "Doe", client.getDob()))
                .thenReturn(Optional.empty());

        OldClientNoteDto noteDto = new OldClientNoteDto();
        noteDto.setGuid("note-1");
        noteDto.setComment("Note 1");
        noteDto.setLoggedUser("user1");
        noteDto.setCreatedDateTime(LocalDateTime.now());
        noteDto.setModifiedDateTime(LocalDateTime.now());

        when(noteService.getOldSystemNoteData(any(OldClientNoteRequestDto.class)))
                .thenReturn(List.of(noteDto));
        when(userRepository.findByLogin("user1")).thenReturn(Optional.empty());

        clientImportService.processClient(client);

        verify(profileRepository, times(1)).save(any(PatientProfile.class));
        verify(userRepository, times(1)).save(any(CompanyUser.class));
        verify(noteRepository, times(1)).save(any(PatientNote.class));
    }

    @Test
    void testProcessClient_existingClient_addsNote() {
        OldClientDto client = new OldClientDto();
        client.setGuid("guid-123");

        PatientProfile existingProfile = new PatientProfile();
        existingProfile.setOldClientGuid("guid-123");
        when(profileRepository.findByOldClientGuidContaining("guid-123"))
                .thenReturn(Optional.of(existingProfile));

        OldClientNoteDto noteDto = new OldClientNoteDto();
        noteDto.setGuid("note-1");
        noteDto.setComment("Note 1");
        noteDto.setLoggedUser("user1");
        noteDto.setCreatedDateTime(LocalDateTime.now());
        noteDto.setModifiedDateTime(LocalDateTime.now());

        when(noteService.getOldSystemNoteData(any(OldClientNoteRequestDto.class)))
                .thenReturn(List.of(noteDto));
        when(userRepository.findByLogin("user1")).thenReturn(Optional.empty());

        clientImportService.processClient(client);

        verify(noteRepository, times(1)).save(any(PatientNote.class));
    }
}
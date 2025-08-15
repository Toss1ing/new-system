package com.example.demo.service.oldSystemGetDataService;

import com.example.demo.dto.oldNote.OldClientNoteDto;
import com.example.demo.dto.oldNote.OldClientNoteRequestDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@Service
public class OldSystemClientNoteService {
    @Value("${old.system.api.note.url}")
    private String oldSystemClientNoteUrl;
    private final RestTemplate restTemplate;

    public OldSystemClientNoteService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<OldClientNoteDto> getOldSystemNoteData(OldClientNoteRequestDto oldClientNoteRequestDto) {
        String url = UriComponentsBuilder.fromUriString(oldSystemClientNoteUrl)
                .toUriString();

        ResponseEntity<List<OldClientNoteDto>> response = restTemplate.exchange(
                url,
                HttpMethod.POST,
                new HttpEntity<>(oldClientNoteRequestDto),
                new ParameterizedTypeReference<>() {
                }
        );

        return response.getBody();
    }
}

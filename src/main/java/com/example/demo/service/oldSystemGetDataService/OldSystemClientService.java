package com.example.demo.service.oldSystemGetDataService;

import com.example.demo.dto.oldClient.OldClientPageDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Service
public class OldSystemClientService {

    @Value("${old.system.api.client.url}")
    private String oldSystemUrl;
    private final RestTemplate restTemplate;

    public OldSystemClientService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public OldClientPageDto getOldSystemUrl(int pageNumber, int pageSize) {
        String url = UriComponentsBuilder.fromUriString(oldSystemUrl)
                .queryParam("page", pageNumber)
                .queryParam("size", pageSize)
                .toUriString();

        return restTemplate.postForObject(url, null, OldClientPageDto.class);
    }

}

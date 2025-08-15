package com.example.demo.service.importService;

import com.example.demo.dto.oldClient.OldClientDto;
import com.example.demo.service.oldSystemGetDataService.OldSystemClientService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ImportService {

    private final OldSystemClientService oldSystemClientService;
    private final ClientImportService clientImportService;

    @Value("${import.page.size}")
    private Integer pageSize;

    public ImportService(OldSystemClientService oldSystemClientService,
                         ClientImportService clientImportService
    ) {
        this.oldSystemClientService = oldSystemClientService;
        this.clientImportService = clientImportService;
    }

    public void runImport() {
        int pageNumber = 0;

        while (true) {
            var oldClientPageDto = oldSystemClientService.getOldSystemUrl(pageNumber, pageSize);

            if (oldClientPageDto.getClients() == null || oldClientPageDto.getClients().isEmpty()) {
                break;
            }

            for (OldClientDto oldClientDto : oldClientPageDto.getClients()) {
                try {
                    if ("ACTIVE".equals(oldClientDto.getStatus())) {
                        clientImportService.processClient(oldClientDto);
                    }
                } catch (Exception ignored) {
                }
            }

            if (pageNumber >= oldClientPageDto.getTotalPages() - 1) break;
            ++pageNumber;
        }
    }

}

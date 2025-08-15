package com.example.demo.service;

import com.example.demo.dto.oldClient.OldClientDto;
import com.example.demo.dto.oldClient.OldClientPageDto;
import com.example.demo.service.importService.ClientImportService;
import com.example.demo.service.importService.ImportService;
import com.example.demo.service.oldSystemGetDataService.OldSystemClientService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.mockito.Mockito.*;

class ImportServiceTest {

    private ImportService importService;
    private OldSystemClientService clientService;
    private ClientImportService clientImportService;

    @BeforeEach
    void setup() {
        clientService = mock(OldSystemClientService.class);
        clientImportService = mock(ClientImportService.class);
        importService = new ImportService(clientService, clientImportService);
        org.springframework.test.util.ReflectionTestUtils.setField(importService, "pageSize", 2);
    }

    @Test
    void testRunImport_multiplePages_callsProcessClient() {
        OldClientDto client1 = new OldClientDto();
        client1.setGuid("guid-1");
        client1.setStatus("ACTIVE");

        OldClientDto client2 = new OldClientDto();
        client2.setGuid("guid-2");
        client2.setStatus("INACTIVE");

        OldClientDto client3 = new OldClientDto();
        client3.setGuid("guid-3");
        client3.setStatus("ACTIVE");

        OldClientPageDto page1 = new OldClientPageDto() {
            public List<OldClientDto> getClients() { return List.of(client1, client2); }
            public int getTotalPages() { return 2; }
        };

        OldClientPageDto page2 = new OldClientPageDto() {
            public List<OldClientDto> getClients() { return List.of(client3); }
            public int getTotalPages() { return 2; }
        };

        when(clientService.getOldSystemUrl(0, 2)).thenReturn(page1);
        when(clientService.getOldSystemUrl(1, 2)).thenReturn(page2);

        importService.runImport();

        verify(clientImportService, times(1)).processClient(client1);
        verify(clientImportService, never()).processClient(client2);
        verify(clientImportService, times(1)).processClient(client3);
    }
}

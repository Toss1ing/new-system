package com.example.demo.dto.oldNote;

import java.time.LocalDate;

public class OldClientNoteRequestDto {

    private String clientGuid;
    private LocalDate dateTo;
    private LocalDate dateFrom;

    public OldClientNoteRequestDto() {
    }

    public OldClientNoteRequestDto(String clientGuid, LocalDate dateTo, LocalDate dateFrom) {
        this.clientGuid = clientGuid;
        this.dateTo = dateTo;
        this.dateFrom = dateFrom;
    }

    public OldClientNoteRequestDto(String clientGuid) {
        this.clientGuid = clientGuid;
        this.dateTo = LocalDate.MAX;
        this.dateFrom = LocalDate.MIN;
    }

    public String getClientGuid() {
        return clientGuid;
    }

    public LocalDate getDateTo() {
        return dateTo;
    }

    public LocalDate getDateFrom() {
        return dateFrom;
    }

    public void setClientGuid(String clientGuid) {
        this.clientGuid = clientGuid;
    }

    public void setDateTo(LocalDate dateTo) {
        this.dateTo = dateTo;
    }

    public void setDateFrom(LocalDate dateFrom) {
        this.dateFrom = dateFrom;
    }
}

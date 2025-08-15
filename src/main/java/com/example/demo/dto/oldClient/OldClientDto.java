package com.example.demo.dto.oldClient;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class OldClientDto {

    private String agency;
    private String guid;
    private String firstName;
    private String lastName;
    private String status;
    private LocalDate dob;
    private LocalDateTime createdDateTime;

    public OldClientDto() {
    }

    public OldClientDto(String agency,
                        String guid,
                        String firstName,
                        String lastName,
                        String status,
                        LocalDate dob,
                        LocalDateTime createdDateTime
    ) {
        this.agency = agency;
        this.guid = guid;
        this.firstName = firstName;
        this.lastName = lastName;
        this.status = status;
        this.dob = dob;
        this.createdDateTime = createdDateTime;
    }

    public String getAgency() {
        return agency;
    }

    public String getGuid() {
        return guid;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getStatus() {
        return status;
    }

    public LocalDate getDob() {
        return dob;
    }

    public LocalDateTime getCreatedDateTime() {
        return createdDateTime;
    }

    public void setAgency(String agency) {
        this.agency = agency;
    }

    public void setGuid(String guid) {
        this.guid = guid;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public void setCreatedDateTime(LocalDateTime createdDateTime) {
        this.createdDateTime = createdDateTime;
    }

}

package com.example.demo.dto.patientProfile;

import java.time.LocalDate;

public class PatientProfileDto {

    private String firstName;

    private String lastName;

    private LocalDate dob;

    private String oldClientGuid;

    private Short statusId;

    public PatientProfileDto() {}

    public PatientProfileDto(String firstName, String lastName, LocalDate dob, String oldClientGuid, Short statusId) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.dob = dob;
        this.statusId = statusId;
    }

    public PatientProfileDto(String firstName, String lastName, LocalDate dob, Short statusId) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.dob = dob;
        this.statusId = statusId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public LocalDate getDob() {
        return dob;
    }

    public String getOldClientGuid() {
        return oldClientGuid;
    }

    public Short getStatusId() {
        return statusId;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public void setOldClientGuid(String oldClientGuid) {
        this.oldClientGuid = oldClientGuid;
    }

    public void setStatusId(Short statusId) {
        this.statusId = statusId;
    }
}

package com.example.demo.dto.patientNote;

import com.example.demo.model.CompanyUser;
import com.example.demo.model.PatientProfile;

public class PatientNoteDto {
    private CompanyUser createdByUser;
    private CompanyUser lastModifiedByUser;
    private String note;
    private PatientProfile patient;

    public PatientNoteDto() {}

    public PatientNoteDto(CompanyUser companyUser, CompanyUser lastModifiedByUser, String note, PatientProfile patientProfile) {
        this.createdByUser = companyUser;
        this.lastModifiedByUser = lastModifiedByUser;
        this.note = note;
        this.patient = patientProfile;
    }

    public CompanyUser getCreatedByUser() {
        return createdByUser;
    }

    public CompanyUser getLastModifiedByUser() {
        return lastModifiedByUser;
    }

    public String getNote() {
        return note;
    }

    public PatientProfile getPatient() {
        return patient;
    }

    public void setCreatedByUser(CompanyUser createdByUser) {
        this.createdByUser = createdByUser;
    }

    public void setLastModifiedByUser(CompanyUser lastModifiedByUser) {
        this.lastModifiedByUser = lastModifiedByUser;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public void setPatient(PatientProfile patient) {
        this.patient = patient;
    }
}

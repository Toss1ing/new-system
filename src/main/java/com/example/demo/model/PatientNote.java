package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "patient_note")
public class PatientNote {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime createdDateTime;

    @Column(nullable = false)
    private LocalDateTime lastModifiedDateTime;

    @ManyToOne
    @JoinColumn(name = "created_by_user_id")
    private CompanyUser createdByUser;

    @ManyToOne
    @JoinColumn(name = "last_modified_by_user_id")
    private CompanyUser lastModifiedByUser;

    @Column(length = 4000)
    private String note;

    private String oldGuid;

    @ManyToOne(optional = false)
    @JoinColumn(name = "patient_id", nullable = false)
    private PatientProfile patient;

    public PatientNote() {
    }

    public PatientNote(LocalDateTime createdDateTime,
                       LocalDateTime lastModifiedDateTime,
                       CompanyUser lastModifiedByUser,
                       CompanyUser createdByUser,
                       String note,
                       String oldGuid,
                       PatientProfile patient
    ) {
        this.createdDateTime = createdDateTime;
        this.lastModifiedDateTime = lastModifiedDateTime;
        this.lastModifiedByUser = lastModifiedByUser;
        this.createdByUser = createdByUser;
        this.note = note;
        this.oldGuid = oldGuid;
        this.patient = patient;
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getCreatedDateTime() {
        return createdDateTime;
    }

    public LocalDateTime getLastModifiedDateTime() {
        return lastModifiedDateTime;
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

    public String getOldGuid() {
        return oldGuid;
    }

    public PatientProfile getPatient() {
        return patient;
    }

    public void setCreatedDateTime(LocalDateTime createdDateTime) {
        this.createdDateTime = createdDateTime;
    }

    public void setLastModifiedDateTime(LocalDateTime lastModifiedDateTime) {
        this.lastModifiedDateTime = lastModifiedDateTime;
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

    void setOldGuid(String oldGuid) {
        this.oldGuid = oldGuid;
    }

    public void setPatient(PatientProfile patient) {
        this.patient = patient;
    }
}

package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "patient_profile")
public class PatientProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;

    private String lastName;

    private LocalDate dob;

    @Column(unique = true)
    private String oldClientGuid;

    @Column(nullable = false)
    private Short statusId;

    @JsonIgnore
    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PatientNote> notes;

    public PatientProfile() {
    }

    public PatientProfile(String firstName,
                          String lastName,
                          LocalDate dob,
                          String oldClientGuid,
                          Short statusId
    ) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.dob = dob;
        this.oldClientGuid = oldClientGuid;
        this.statusId = statusId;
    }

    public Long getId() {
        return id;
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

    public List<PatientNote> getNotes() {
        return notes;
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

    public void setNotes(List<PatientNote> notes) {
        this.notes = notes;
    }
}


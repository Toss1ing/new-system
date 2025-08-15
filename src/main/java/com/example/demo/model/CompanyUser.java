package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.List;

@Entity
@Table(name = "company_user")
public class CompanyUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String login;

    @JsonIgnore
    @OneToMany(mappedBy = "createdByUser")
    private List<PatientNote> createdNotes;

    @JsonIgnore
    @OneToMany(mappedBy = "lastModifiedByUser")
    private List<PatientNote> modifiedNotes;

    public CompanyUser() {
    }

    public CompanyUser(String login) {
        this.login = login;
    }

    public String getLogin() {
        return login;
    }

    public List<PatientNote> getCreatedNotes() {
        return createdNotes;
    }

    public List<PatientNote> getModifiedNotes() {
        return modifiedNotes;
    }

    public Long getId() {
        return id;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public void setCreatedNotes(List<PatientNote> createdNotes) {
        this.createdNotes = createdNotes;
    }

    public void setModifiedNotes(List<PatientNote> modifiedNotes) {
        this.modifiedNotes = modifiedNotes;
    }
}

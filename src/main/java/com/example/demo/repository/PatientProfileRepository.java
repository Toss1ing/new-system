package com.example.demo.repository;

import com.example.demo.model.PatientProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface PatientProfileRepository extends JpaRepository<PatientProfile, Long> {

    @Query("SELECT p FROM PatientProfile p " +
            "WHERE (p.oldClientGuid LIKE CONCAT(:guid,',%') " +
            "OR p.oldClientGuid LIKE CONCAT('%,',:guid,',%') " +
            "OR p.oldClientGuid LIKE CONCAT('%,',:guid) " +
            "OR p.oldClientGuid = :guid)")
    Optional<PatientProfile> findByOldClientGuidContaining(@Param("guid") String guid);

    Optional<PatientProfile> findFirstByFirstNameAndLastNameAndDob(String firstName, String lastName, LocalDate dob);
}

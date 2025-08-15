package com.example.demo.controller;

import com.example.demo.dto.companyUser.CompanyUserDto;
import com.example.demo.service.CompanyUserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/company-user")
public class CompanyUserController {

    private final CompanyUserService companyUserService;

    public CompanyUserController(CompanyUserService companyUserService) {
        this.companyUserService = companyUserService;
    }

    @GetMapping("")
    public ResponseEntity<List<CompanyUserDto>> findAddCompanyUser() {
        return new ResponseEntity<>(companyUserService.findAllCompanyUsers(), HttpStatus.OK);
    }

    @PostMapping("")
    public ResponseEntity<CompanyUserDto> saveCompanyUser(@RequestBody CompanyUserDto companyUserDto) {
        return new ResponseEntity<>(companyUserService.saveCompanyUser(companyUserDto), HttpStatus.ACCEPTED);
    }

}

package com.example.demo.service;

import com.example.demo.dto.companyUser.CompanyUserDto;
import com.example.demo.model.CompanyUser;
import com.example.demo.repository.CompanyUserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CompanyUserService {

    private final ModelMapper modelMapper;
    private final CompanyUserRepository companyUserRepository;

    public CompanyUserService(CompanyUserRepository companyUserRepository,
                              ModelMapper modelMapper
    ) {
        this.companyUserRepository = companyUserRepository;
        this.modelMapper = modelMapper;
    }

    public List<CompanyUserDto> findAllCompanyUsers() {
        return companyUserRepository
                .findAll()
                .stream()
                .map(companyUser -> modelMapper.map(companyUser, CompanyUserDto.class))
                .collect(Collectors.toList());
    }

    public CompanyUserDto saveCompanyUser(CompanyUserDto companyUserDto) {
        CompanyUser companyUser = modelMapper.map(companyUserDto, CompanyUser.class);

        return modelMapper.map(companyUserRepository.save(companyUser), CompanyUserDto.class);
    }

}

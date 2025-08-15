package com.example.demo.dto.companyUser;

public class CompanyUserDto {

    private String login;

    public CompanyUserDto() {
    }

    public CompanyUserDto(String login) {
        this.login = login;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

}

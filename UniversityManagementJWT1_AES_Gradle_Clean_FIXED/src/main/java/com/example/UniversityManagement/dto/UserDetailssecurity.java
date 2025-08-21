package com.example.UniversityManagement.dto;

import jakarta.validation.constraints.NotBlank;

public class UserDetailssecurity
{
    @NotBlank(message = "Not Empty")
    private String email;
    @NotBlank(message = "Invalid Data")
    private String pass;

   public UserDetailssecurity()
    {

    }
    public UserDetailssecurity(String email,String pass)
    {
        this.email=email;
        this.pass=pass;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }
}

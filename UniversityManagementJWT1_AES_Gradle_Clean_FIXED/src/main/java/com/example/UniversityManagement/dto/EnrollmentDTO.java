package com.example.UniversityManagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class EnrollmentDTO
{
    @NotNull(message = "Must Be Filed With Some Value")
    @Email(message = "Invalid Email")
    @NotBlank(message ="Invalid Data")
    private String email; //for student

    @NotNull(message = "Must Be Filed With Some Value")
    @NotBlank(message ="Invalid Data")
    private String coursename; //for course

    public  EnrollmentDTO()
    {

    }
    public EnrollmentDTO(String email,String coursename)
    {
        this.email=email;
        this.coursename=coursename;
    }

    public String getEmail()
    {
        return email;
    }

    public void setEmail(String email)
    {
        this.email = email;
    }

    public String getCoursename()
    {
        return coursename;
    }

    public void setCoursename(String coursename)
    {
        this.coursename = coursename;
    }
}

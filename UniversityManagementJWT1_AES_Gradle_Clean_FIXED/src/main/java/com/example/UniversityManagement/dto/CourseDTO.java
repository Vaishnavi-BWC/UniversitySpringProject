package com.example.UniversityManagement.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CourseDTO
{
    private long cid;

    @NotBlank(message = "name is required")
    @NotNull(message = "Name is Must Have Some Data")
    private String coursename;

    public CourseDTO()
    {

    }
    public CourseDTO(long cid,String coursename)
    {
        this.cid=cid;
        this.coursename=coursename;
    }
    public long getCid()
    {
        return cid;
    }

    public void setCid(long cid)
    {
        this.cid = cid;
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

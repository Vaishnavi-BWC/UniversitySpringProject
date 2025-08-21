package com.example.UniversityManagement.service;

import com.example.UniversityManagement.dto.UserDetailssecurity;
import com.example.UniversityManagement.entity.EntryData;
import com.example.UniversityManagement.entity.FacultyCoursejoin;
import com.example.UniversityManagement.repositery.EntryDatarepo;
import com.example.UniversityManagement.repositery.FacultyCourseJoinrepo;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class FacultyService
{
    private  final FacultyCourseJoinrepo frepo;
    private final EntryDatarepo er;
    public FacultyService(FacultyCourseJoinrepo frepo, EntryDatarepo er)
    {
        this.er=er;
        this.frepo=frepo;
    }
    public List<FacultyCoursejoin> getCourseByFaculty(@Valid UserDetailssecurity request)
    {
        String email = request.getEmail();

        EntryData d = er.findByEmail(email)
                .orElse(null);

        if (d != null && ("Faculty".equalsIgnoreCase(d.getRole()))) {
            return frepo.findByStudent_Id(d.getId());
        } else {
            return new ArrayList<>();
        }
    }

}

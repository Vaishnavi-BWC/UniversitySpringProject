package com.example.UniversityManagement.controller;

import com.example.UniversityManagement.dto.UserDetailssecurity;
import com.example.UniversityManagement.entity.FacultyCoursejoin;
import com.example.UniversityManagement.service.FacultyService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Faculty")
public class FacultyCtrl
{
    private final FacultyService fser;
    public FacultyCtrl(FacultyService fser)
    {
        this.fser=fser;
    }
    //if we want to get data we need to pass email and pas
    @PostMapping("/getCourseByFaculty")
    public ResponseEntity<?>getCourseByFaculty(@Valid @RequestBody UserDetailssecurity request)
    {
        List<FacultyCoursejoin> data=fser.getCourseByFaculty(request);

        return ResponseEntity.ok(data);
    }
}

package com.example.UniversityManagement.controller;

import com.example.UniversityManagement.dto.EnrollmentDTO;
import com.example.UniversityManagement.service.Enrollmentservice;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminCtrl
{
    private final Enrollmentservice eser;

    public AdminCtrl(Enrollmentservice eser)
    {
        this.eser=eser;
    }
    @PostMapping("/EnrollFaculty")
    public ResponseEntity<?>EnrollFaculty(@RequestBody  EnrollmentDTO request)
    {
        if(eser.EnrollFaculty(request))
        {
            return ResponseEntity.ok(request.getEmail()+" Faculty Enrolled Sucessfully for course "+request.getCoursename());
        }
        return ResponseEntity.ok("yes");
    }
    @GetMapping("/ViewFacultyEnrollCourse")
    public ResponseEntity<?>ViewFacultyWithCourse()
    {
            return ResponseEntity.ok(eser.ViewFacultyWithCourse());
    }

}

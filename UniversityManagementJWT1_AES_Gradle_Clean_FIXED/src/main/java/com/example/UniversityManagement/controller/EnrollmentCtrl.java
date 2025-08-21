package com.example.UniversityManagement.controller;

import com.example.UniversityManagement.dto.EnrollmentDTO;
import com.example.UniversityManagement.entity.Enrollment;
import com.example.UniversityManagement.service.Enrollmentservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Enrollment")
public class EnrollmentCtrl
{

    private Enrollmentservice eser;

    public EnrollmentCtrl()
    {

    }
    @Autowired
    public EnrollmentCtrl(Enrollmentservice eser)
    {
        this.eser=eser;
    }
    //enrooll student
    @PostMapping("/Enrollstudent")
    public ResponseEntity<?> Enrollstudent(@RequestBody EnrollmentDTO enroll) {
       try
       {
            if(eser.Enrollstudent(enroll))
            {
                return  ResponseEntity.ok(enroll.getEmail()+" User Enrolled Sucessfully for course "+enroll.getCoursename());
            }
            else
            {
                return ResponseEntity.ok("Invalid Credintial");
            }
       }
       catch (Exception e)
       {
           return ResponseEntity.ok("Something get Wrong");
       }
    }
    //view Enrollments only by admin
    @GetMapping("/ViewEnrollStudent")
    public ResponseEntity<?>ViewEnrollStudent()
    {
        List<Enrollment> e=eser.ViewEnrollStudent();
        return ResponseEntity.ok(e);
    }


}

package com.example.UniversityManagement.controller;

import com.example.UniversityManagement.dto.CourseDTO;
import com.example.UniversityManagement.dto.EntryDataDTO;
import com.example.UniversityManagement.dto.UserDetailssecurity;
import com.example.UniversityManagement.entity.Course;
import com.example.UniversityManagement.entity.EntryData;
import com.example.UniversityManagement.service.Courseservice;
import com.example.UniversityManagement.service.EntryDataservice;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/course")
public class CourseCtrl
{
    private Courseservice cser;
    private EntryDataservice ser;
    public CourseCtrl()
    {

    }
    @Autowired
    public CourseCtrl(Courseservice cser,EntryDataservice ser)
    {
        this.cser=cser;
        this.ser=ser;
    }

//to addd course by admin only

    @PostMapping("/addCourse")
    public ResponseEntity<?> addCourse(@Valid @RequestBody CourseDTO dto)
    {

        // 1. Check if the user is admin
        // 2. If admin, save course
        try {
            CourseDTO savedData = cser.addCourse(dto);
            return ResponseEntity.ok(savedData);
        }
        catch (Exception e)
        {
            return  ResponseEntity.ok("Duplicate Course Entered");
        }
    }


    //method to check is admin or not cuurently not need of it
    public Boolean checkData(String email,String pass)
    {
        System.out.println(email+pass);
        List<EntryData>data=ser.getByUserName(email);
        System.out.println(data.get(0).getRole());
        //data.size()!=0 && && data.get(0).getPass()==pass
        if(data.size()!=0 && data.get(0).getRole().equals("admin") && data.get(0).getPass().equals(pass))
        {
            System.out.println("yes");
           return true;
        }
        return false;
    }
    //VIEW COURSE
    @GetMapping("/ViewCourse")
    public ResponseEntity<List<CourseDTO>>viewcourse()
    {
            List<CourseDTO>data=cser.viewcourse();
            return ResponseEntity.ok(data);
    }
    //delete course
    @DeleteMapping("/deleteCourse")
    public ResponseEntity<?> deleteCourse(@RequestParam String coursename) {
        try {
            cser.deleteCourseByName(coursename);
            return ResponseEntity.ok("Course deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.status(404).body("Course not found");
        }
    }
    @PutMapping("/updateCourseName")
    public ResponseEntity<?> updateCourseName(@RequestBody Map<String, String> request) {
        String oldName = request.get("oldName");
        String newName = request.get("newName");

        try {
            CourseDTO updatedCourse = cser.updateCourseName(oldName, newName);
            return ResponseEntity.ok("Course "+oldName+" is updated with "+newName);
        } catch (RuntimeException e) {
            return ResponseEntity.ok("No Course Found With This name");
        }
    }


}

package com.example.UniversityManagement.service;

import com.example.UniversityManagement.dto.CourseDTO;
import com.example.UniversityManagement.dto.EntryDataDTO;
import com.example.UniversityManagement.entity.Course;
import com.example.UniversityManagement.entity.EntryData;
import com.example.UniversityManagement.repositery.Courserepo;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Courseservice
{

    private Courserepo cr;

    public Courseservice(Courserepo cr)
    {
        this.cr=cr;
    }
    public CourseDTO addCourse(@Valid CourseDTO dto)
    {
        Course entity = new Course();

        entity.setCoursename(dto.getCoursename());
        // Save entity
        Course savedEntity = cr.save(entity);

        // Convert saved entity → DTO
        CourseDTO responseDTO = new CourseDTO();
        responseDTO.setCid(savedEntity.getCid());
        responseDTO.setCoursename(savedEntity.getCoursename());

        return responseDTO;
    }
    //to view course service
    public List<CourseDTO> viewcourse()
    {
        return cr.findAll()
                .stream()
                .map(entity -> new CourseDTO(
                        entity.getCid(),
                        entity.getCoursename()
                ))
                .toList();
    }

    public void deleteCourseByName(String coursename) {
        Course course = cr.findByCoursename(coursename)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        cr.delete(course);
    }

    public CourseDTO updateCourseName(String oldName, String newName)
    {
        Course course = cr.findByCoursename(oldName)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        course.setCoursename(newName);
        cr.save(course);

        CourseDTO dto = new CourseDTO();
        dto.setCoursename(course.getCoursename());
        return dto;
    }
}

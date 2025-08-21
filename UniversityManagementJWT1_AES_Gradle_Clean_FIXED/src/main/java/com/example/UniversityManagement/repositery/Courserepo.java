package com.example.UniversityManagement.repositery;

import com.example.UniversityManagement.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface Courserepo extends JpaRepository<Course,Long>
{
    Optional<Course> findByCoursename(String coursename);
}

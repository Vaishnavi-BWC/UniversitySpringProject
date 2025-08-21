package com.example.UniversityManagement.repositery;

import com.example.UniversityManagement.entity.FacultyCoursejoin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FacultyCourseJoinrepo extends JpaRepository<FacultyCoursejoin,Long>
{

    List<FacultyCoursejoin> findByStudent_Id(Long id);


}

package com.example.UniversityManagement.repositery;

import com.example.UniversityManagement.entity.Enrollment;
import com.example.UniversityManagement.entity.EntryData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Enrollmentrepo extends JpaRepository<Enrollment,Long>
{
}

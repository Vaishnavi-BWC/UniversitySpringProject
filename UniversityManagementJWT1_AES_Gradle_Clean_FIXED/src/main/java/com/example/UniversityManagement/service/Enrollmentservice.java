package com.example.UniversityManagement.service;

import com.example.UniversityManagement.dto.EnrollmentDTO;
import com.example.UniversityManagement.entity.Course;
import com.example.UniversityManagement.entity.Enrollment;
import com.example.UniversityManagement.entity.EntryData;
import com.example.UniversityManagement.entity.FacultyCoursejoin;
import com.example.UniversityManagement.repositery.Courserepo;
import com.example.UniversityManagement.repositery.Enrollmentrepo;
import com.example.UniversityManagement.repositery.EntryDatarepo;
import com.example.UniversityManagement.repositery.FacultyCourseJoinrepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Enrollmentservice {

    private final Enrollmentrepo er;
    private final EntryDatarepo studentRepo;
    private final Courserepo courseRepo;
    private final FacultyCourseJoinrepo fr;

    public Enrollmentservice(Enrollmentrepo er, EntryDatarepo studentRepo, Courserepo courseRepo, FacultyCourseJoinrepo fr) {
        this.er = er;
        this.studentRepo = studentRepo;
        this.courseRepo = courseRepo;
        this.fr = fr;
    }

    public boolean Enrollstudent(EnrollmentDTO enroll) {
        // Find student
        EntryData student = (EntryData) studentRepo.findByEmail(enroll.getEmail())
                .orElseThrow(() -> new RuntimeException("Student not found"));

        // Find course
        if(student.getRole().equals("student")) {
            Course course = courseRepo.findByCoursename(enroll.getCoursename())
                    .orElseThrow(() -> new RuntimeException("Course not found"));

            // Create enrollment
            Enrollment enrollment = new Enrollment();
            enrollment.setStudent(student);
            enrollment.setCourse(course);

            er.save(enrollment);
            return true;
        }
        return  false;
    }

    public List<Enrollment> ViewEnrollStudent()
    {
        return er.findAll();
    }

    public boolean EnrollFaculty(EnrollmentDTO enroll) {
        // Find student
        EntryData faculty = (EntryData) studentRepo.findByEmail(enroll.getEmail())
                .orElseThrow(() -> new RuntimeException("Faculty not found"));

        // Find course
        if(faculty.getRole().equals("Faculty")||faculty.getRole().equals("faculty")) {
            Course course = courseRepo.findByCoursename(enroll.getCoursename())
                    .orElseThrow(() -> new RuntimeException("Course not found"));

            // Create enrollment
            FacultyCoursejoin enrollment = new FacultyCoursejoin();
            enrollment.setStudent(faculty);
            enrollment.setCourse(course);

            fr.save(enrollment);
            return true;
        }
        return  false;
    }
    public List<FacultyCoursejoin>ViewFacultyWithCourse()
    {
        return fr.findAll();
    }
}


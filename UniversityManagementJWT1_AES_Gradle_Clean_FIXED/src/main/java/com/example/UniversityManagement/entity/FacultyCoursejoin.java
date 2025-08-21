package com.example.UniversityManagement.entity;

import jakarta.persistence.*;

@Entity
@Table(name="FacultyCourseJoin")
public class FacultyCoursejoin
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "Faculty_id", referencedColumnName = "id") // FK
    private EntryData student;

    @ManyToOne
    @JoinColumn(name = "course_id", referencedColumnName = "cid") // FK
    private Course course;

    public FacultyCoursejoin()
    {

    }
    public FacultyCoursejoin(Long id,EntryData student,Course course)
    {
        this.student=student;
        this.id=id;
        this.course=course;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public EntryData getStudent() {
        return student;
    }

    public void setStudent(EntryData student) {
        this.student = student;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    @Override
    public String toString() {
        return "FacultyCoursejoin{" +
                "id=" + id +
                ", student=" + student +
                ", course=" + course +
                '}';
    }

}

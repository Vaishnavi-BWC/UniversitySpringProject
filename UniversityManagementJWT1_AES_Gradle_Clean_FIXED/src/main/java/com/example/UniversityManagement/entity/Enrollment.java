package com.example.UniversityManagement.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Enrollment")
public class Enrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;  // primary key for enrollment

    @ManyToOne
    @JoinColumn(name = "student_id", referencedColumnName = "id") // FK
    private EntryData student;

    @ManyToOne
    @JoinColumn(name = "course_id", referencedColumnName = "cid") // FK
    private Course course;


    public Enrollment()
    {

    }
    public Enrollment(Long id,EntryData student,Course course)
    {
        this.id=id;
        this.student=student;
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
        return "Enrollment{" +
                "id=" + id +
                ", student=" + student +
                ", course=" + course +
                '}';
    }
}


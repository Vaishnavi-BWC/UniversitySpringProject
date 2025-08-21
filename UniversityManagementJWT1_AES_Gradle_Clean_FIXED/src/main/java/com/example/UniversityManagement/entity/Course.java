package com.example.UniversityManagement.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Course")
public class Course
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
        private long cid;
    @Column(unique = true,name = "coursename")

        private String coursename;

        public Course()
        {

        }
        public Course(long cid,String coursename)
        {
            this.cid=cid;
            this.coursename=coursename;
        }

    public long getCid()
    {
        return cid;
    }

    public void setCid(long cid)
    {
        this.cid = cid;
    }

    public String getCoursename()
    {
        return coursename;
    }

    public void setCoursename(String coursename)
    {
        this.coursename = coursename;
    }
}

package com.example.UniversityManagement.entity;

import jakarta.persistence.*;


@Entity
@Table(name="EntryData")
public class EntryData
{
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String name;

        @Column(unique = true)
        private String email;

        private String pass;

        private String role;

        public EntryData()
        {

        }
        public EntryData(Long id,String name,String email,String role,String pass)
        {
                this.id=id;
                this.name=name;
                this.email=email;
                this.pass=pass;
                this.role=role;
        }
        public Long getId()
        {
            return id;
        }
        public void setId(Long id)
        {
            this.id = id;
        }

        public String getName()
        {
            return name;
        }

        public void setName(String name)
        {
            this.name = name;
        }
        public void setEmail(String email)
        {
            this.email=email;
        }
        public String getEmail()
        {
            return email;
        }
        public void setRole(String role)
        {
            this.role=role;
        }
        public String getRole()
        {
            return role;
        }
        public void setPass(String pass)
        {
            this.pass=pass;
        }
        public String getPass()
        {
            return pass;
        }
         @Override
        public String toString()
         {
                return "EntryData{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", pass='" + pass + '\'' +
                ", role='" + role + '\'' +
                '}';
        }
}

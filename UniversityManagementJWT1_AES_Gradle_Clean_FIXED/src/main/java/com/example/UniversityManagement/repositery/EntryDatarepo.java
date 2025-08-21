package com.example.UniversityManagement.repositery;

import com.example.UniversityManagement.dto.UserDetailssecurity;
import com.example.UniversityManagement.entity.EntryData;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EntryDatarepo extends JpaRepository<EntryData,Long>
{
    List<EntryData> findByRole(String role);
    List<EntryData>getStudentByEmail(String email);

    Optional<EntryData> findByEmail(String email);

    //repo
}

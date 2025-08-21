package com.example.UniversityManagement.service;

import com.example.UniversityManagement.dto.EntryDataDTO;
import com.example.UniversityManagement.entity.EntryData;
import com.example.UniversityManagement.repositery.EntryDatarepo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EntryDataservice {

    private final EntryDatarepo repo;

    public EntryDataservice(EntryDatarepo repo) {
        this.repo = repo;
    }

    public EntryDataDTO addStudent(EntryDataDTO dto) {
        // Convert DTO → Entity
        EntryData entity = new EntryData();
        entity.setName(dto.getName());
        entity.setEmail(dto.getEmail());
        entity.setRole(dto.getRole());
        entity.setPass(dto.getPass());

        // Save entity
        EntryData savedEntity = repo.save(entity);

        // Convert saved entity → DTO
        EntryDataDTO responseDTO = new EntryDataDTO();
        responseDTO.setId(savedEntity.getId());
        responseDTO.setName(savedEntity.getName());
        responseDTO.setEmail(savedEntity.getEmail());
        responseDTO.setRole(savedEntity.getRole());

        return responseDTO;
    }

    public List<EntryDataDTO> getall() {
        return repo.findAll()
                .stream()
                .map(entity -> new EntryDataDTO(
                        entity.getId(),
                        entity.getName(),
                        entity.getEmail(),
                        entity.getRole()
                ))
                .toList();
    }

    public List<EntryDataDTO> getAllStudentByRole(String role) {
        List<EntryData> entities = repo.findByRole(role);
        List<EntryDataDTO> dtoList = new ArrayList<>();

        for (EntryData entity : entities) {
            dtoList.add(new EntryDataDTO(
                    entity.getId(),
                    entity.getName(),
                    entity.getEmail(),
                    entity.getRole()
            ));
        }

        return dtoList;
    }

    public List<EntryData> getByUserName(String email)
    {
        List<EntryData>entities=repo.getStudentByEmail(email);

        return entities;
    }


    public boolean deleteById(Long id)
    {
        repo.deleteById(id);
        return true;
    }
}

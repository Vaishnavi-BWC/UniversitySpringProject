package com.example.UniversityManagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

public class EntryDataDTO {

    private Long id;

    //used lambook for getter and setter method

    @Setter
    @Getter

    
    @NotBlank(message = "Name is required") // No null or empty string allowed
    @Size(min = 2, message = "Name must have at least 2 characters")
    @NotNull(message = "Feild Must Have Some Value")
    private String name;

    @Setter
    @Getter
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format") // Must be a valid email
    private String email;

    @Getter
    @Setter
    @NotBlank(message = "Role is required")
    @NotNull(message = "Required Role Null or Empty not allowed")
    private String role;

    @Getter
    @Setter
    @NotBlank(message = "Password is required")
    private String pass;

    public EntryDataDTO() {
    }

    public EntryDataDTO(Long id, String name, String email, String role)
    {
        this.id = id;
        this.name = name;
        this.email = email;
        this.role = role;
    }

    // Getters and setters...
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

}

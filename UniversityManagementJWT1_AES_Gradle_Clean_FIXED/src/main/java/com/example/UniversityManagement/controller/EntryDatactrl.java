package com.example.UniversityManagement.controller;

import com.example.UniversityManagement.dto.EntryDataDTO;
import com.example.UniversityManagement.service.EntryDataservice;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/dataentry")
public class EntryDatactrl {

    private final EntryDataservice ser;

    public EntryDatactrl(EntryDataservice ser)
    {
        this.ser = ser;
    }

    @PostMapping("/savedata")
    public ResponseEntity<?> addData(@Valid @RequestBody EntryDataDTO dto) {
        try {
            EntryDataDTO savedData = ser.addStudent(dto);
            return ResponseEntity.ok(savedData);
        }
        catch (Exception e)
        {
            return ResponseEntity.ok("Duplicate Username");
        }

    }

    @GetMapping("/getAll")
    public ResponseEntity<List<EntryDataDTO>>getallData()
    {
        List<EntryDataDTO>alldata=ser.getall();
        return ResponseEntity.ok(alldata);
    }
    //getbyrole
    @GetMapping("/getStudent/{role}")
    public ResponseEntity<List<?>>getallStudent(@PathVariable String role)
    {
        try {
            List<EntryDataDTO> allstudent = ser.getAllStudentByRole(role);

            return ResponseEntity.ok(allstudent);
        }
        catch (Exception e)
        {
            List<String>str=new ArrayList<>();
            str.add("Only Admin can see data");
            return ResponseEntity.ok(str);
        }
    }
    //updateentry

    //delete
    @GetMapping("/DeleteUser/{id}")
    public String DeleteCourse(@PathVariable Long id)
    {
        ser.deleteById(id);
        return "User deleted suecssfully";
    }

    //to update data remaining

}

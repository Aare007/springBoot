package com.amarnath.module2.controllers;

import com.amarnath.module2.dto.EmployeeDTO;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping(path = "/employees")
public class EmployeeController {
//    @GetMapping(path = "/getSecretMessage")
//    public String getMySuperSecretMessage(){
//        return "Hello";
//    }

    @GetMapping(path = "{employeeId}")
    public EmployeeDTO getEmployeeById(@PathVariable Long employeeId){
        return new EmployeeDTO(
                employeeId,
                "Amarnath",
                "Amarnath@email.com",
                22,
                LocalDate.of(2015, 1, 1),
                false);
    }

    @GetMapping
    public String getAllEmployees(@RequestParam(required = false) Integer age){
        return "hi age " + age;
    }

    @PostMapping
    public EmployeeDTO createNewEmployee(@RequestBody EmployeeDTO inputEmployee){
        inputEmployee.setId(100L);
        return inputEmployee;
    }

    @PutMapping
    public String updateEmployeeById(){
        return "Hello from PUT";
    }
}

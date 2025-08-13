package com.emp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RequestDTO {
    private String firstName;
    private String lastName;
    private String role;
    private String department;
    private String email;
    private Long contact;
    private Double salary;
}

package com.emp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity(name = "employee")
@Table()
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name", nullable = false)
    @NotBlank(message = "Please enter first name")
    private String firstName;
    @Column(name = "last_name", nullable = false)
    @NotBlank(message = "Please enter last name")
    private String lastName;

    @Column(name = "role", nullable = false)
    @NotBlank(message = "Please assign a role")
    private String role;

    @Column(name = "department", nullable = false)
    @NotBlank(message = "Please enter department")
    private String department;

    @Column(name = "email",unique = true)
    @NotBlank(message = "Please enter email")
    @Email(message = "Please enter a valid email address", regexp = "^[A-Za-z][A-Za-z0-9.]*@xyz\\.com$")
    private String email;

    @Column(name = "contact",unique = true)
    @NotBlank(message = "Please enter contact number")
    @Pattern(regexp = "^[6-9][0-9]{9}$",message = "Please enter a valid contact number")
    private Long contact;

    @NotBlank(message = "Please enter salary")
    private Double salary;

}

package com.emp.service;

import com.emp.dto.RequestDTO;
import com.emp.model.Employee;

public interface EmployeeServices {
    // Define methods for employee services here, e.g.:
    // List<ResponseDTO> getAllEmployees();
    // Employee getEmployeeById(Long id);
     Employee addEmployee(RequestDTO request);
    // Employee updateEmployee(Long id, RequestDTO request);
    // void deleteEmployee(Long id);
}

package com.emp.service;

import com.emp.dto.RequestDTO;
import com.emp.model.Employee;
import com.emp.repository.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImplementation implements EmployeeServices{

    @Autowired
    private EmployeeRepository repository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public Employee addEmployee(RequestDTO request) {
        Employee newEmployee = modelMapper.map(request, Employee.class);
        
        return null;
    }
}

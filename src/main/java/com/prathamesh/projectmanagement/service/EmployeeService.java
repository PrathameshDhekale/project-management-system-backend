package com.prathamesh.projectmanagement.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prathamesh.projectmanagement.dto.EmployeeDTO;
import com.prathamesh.projectmanagement.entity.Employee;
import com.prathamesh.projectmanagement.entity.Project;
import com.prathamesh.projectmanagement.exception.ResourceNotFoundException;
import com.prathamesh.projectmanagement.repository.EmployeeRepository;
import com.prathamesh.projectmanagement.repository.ProjectRepository;

@Service
public class EmployeeService {

    private static final Logger logger =
            LoggerFactory.getLogger(EmployeeService.class);

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private ProjectRepository projectRepository;

    public Employee saveEmployee(EmployeeDTO employeeDTO) {

        logger.info("Saving Employee...");

        Project project = projectRepository.findById(employeeDTO.getProjectId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Project not found with ID : " + employeeDTO.getProjectId()));

        Employee employee = new Employee();

        employee.setEmployeeName(employeeDTO.getEmployeeName());
        employee.setEmail(employeeDTO.getEmail());
        employee.setDesignation(employeeDTO.getDesignation());

        employee.setProject(project);

        Employee savedEmployee = employeeRepository.save(employee);

        logger.info("Employee Saved Successfully");

        return savedEmployee;  
        
    }
    public List<Employee> getAllEmployees() {

        logger.info("Fetching all employees");

        return employeeRepository.findAll();
    }
    public Employee getEmployeeById(Integer id) {

        logger.info("Fetching employee with ID : {}", id);

        return employeeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found with ID : " + id));
    }
    
    public Employee updateEmployee(Integer id, EmployeeDTO employeeDTO) {

        logger.info("Updating employee with ID : {}", id);

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found with ID : " + id));

        Project project = projectRepository.findById(employeeDTO.getProjectId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Project not found with ID : " + employeeDTO.getProjectId()));

        employee.setEmployeeName(employeeDTO.getEmployeeName());
        employee.setEmail(employeeDTO.getEmail());
        employee.setDesignation(employeeDTO.getDesignation());
        employee.setProject(project);

        Employee updatedEmployee = employeeRepository.save(employee);

        logger.info("Employee updated successfully");

        return updatedEmployee;
    }
    public void deleteEmployee(Integer id) {

        logger.info("Deleting employee with ID : {}", id);

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found with ID : " + id));

        employeeRepository.delete(employee);

        logger.info("Employee deleted successfully");
    }
}
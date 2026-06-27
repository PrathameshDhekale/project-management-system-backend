package com.prathamesh.projectmanagement.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prathamesh.projectmanagement.dto.ProjectDTO;
import com.prathamesh.projectmanagement.entity.Customer;
import com.prathamesh.projectmanagement.entity.Project;
import com.prathamesh.projectmanagement.exception.ResourceNotFoundException;
import com.prathamesh.projectmanagement.repository.CustomerRepository;
import com.prathamesh.projectmanagement.repository.ProjectRepository;

@Service
public class ProjectService {

    private static final Logger logger =
            LoggerFactory.getLogger(ProjectService.class);

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private CustomerRepository customerRepository;


public Project saveProject(ProjectDTO projectDTO) {

    logger.info("Saving Project...");

    Customer customer = customerRepository.findById(projectDTO.getCustomerId())
            .orElseThrow(() ->
                    new ResourceNotFoundException("Customer not found with ID : " + projectDTO.getCustomerId()));

    Project project = new Project();

    project.setProjectName(projectDTO.getProjectName());
    project.setDescription(projectDTO.getDescription());
    project.setStatus(projectDTO.getStatus());

    project.setCustomer(customer);

    Project savedProject = projectRepository.save(project);

    logger.info("Project Saved Successfully");

    return savedProject;
}

public List<Project> getAllProjects() {

    logger.info("Fetching all projects");

    return projectRepository.findAll();
}

public Project getProjectById(Integer id) {

    logger.info("Fetching project with ID : {}", id);

    return projectRepository.findById(id)
            .orElseThrow(() ->
                    new ResourceNotFoundException("Project not found with ID : " + id));
}

public Project updateProject(Integer id, ProjectDTO projectDTO) {

    logger.info("Updating project with ID : {}", id);

    Project project = projectRepository.findById(id)
            .orElseThrow(() ->
                    new ResourceNotFoundException("Project not found with ID : " + id));

    Customer customer = customerRepository.findById(projectDTO.getCustomerId())
            .orElseThrow(() ->
                    new ResourceNotFoundException("Customer not found with ID : "
                            + projectDTO.getCustomerId()));

    project.setProjectName(projectDTO.getProjectName());
    project.setDescription(projectDTO.getDescription());
    project.setStatus(projectDTO.getStatus());
    project.setCustomer(customer);

    logger.info("Project updated successfully");

    return projectRepository.save(project);
}
public void deleteProject(Integer id) {

    logger.info("Deleting project with ID : {}", id);

    Project project = projectRepository.findById(id)
            .orElseThrow(() ->
                    new ResourceNotFoundException("Project not found with ID : " + id));

    projectRepository.delete(project);

    logger.info("Project deleted successfully");
}
}
package com.prathamesh.projectmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.prathamesh.projectmanagement.entity.Project;
public interface ProjectRepository extends JpaRepository<Project, Integer> {

}

package com.prathamesh.projectmanagement.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;


@NoArgsConstructor
@AllArgsConstructor
public class ProjectDTO {

    @NotBlank(message = "Project name is required")
    private String projectName;

    private String description;

    @NotBlank(message = "Status is required")
    private String status;

    private Integer customerId;

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Integer getCustomerId() {
		return customerId;
	}

	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}

	public ProjectDTO(@NotBlank(message = "Project name is required") String projectName, String description,
			@NotBlank(message = "Status is required") String status, Integer customerId) {
		super();
		this.projectName = projectName;
		this.description = description;
		this.status = status;
		this.customerId = customerId;
	}

	public ProjectDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

    
}
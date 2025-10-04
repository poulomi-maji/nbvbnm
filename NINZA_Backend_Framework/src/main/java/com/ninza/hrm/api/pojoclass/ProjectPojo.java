package com.ninza.hrm.api.pojoclass;

public class ProjectPojo {
	
	String projectName;
	String status;
	String createdBy;
	
	
	public ProjectPojo() {}
	public ProjectPojo(String projectName, String status, String createdBy) {
		super();
		this.projectName = projectName;
		this.status = status;
		this.createdBy = createdBy;
		
	}
	public String getProjectName() {
		return projectName;
	}
	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	

}

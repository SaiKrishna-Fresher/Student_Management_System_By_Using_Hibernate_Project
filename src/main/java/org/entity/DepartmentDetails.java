package org.entity;


import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
public class DepartmentDetails
{
	@Id 
    private int hodId;
    private String hodName;
    private String subject;
    
    public DepartmentDetails() {}

	public DepartmentDetails(int hodId, String hodName, String subject) 
	{
		this.hodId = hodId;
		this.hodName = hodName;
		this.subject = subject;
	}

	public int getHodId() {
		return hodId;
	}

	public void setHodId(int hodId) {
		this.hodId = hodId;
	}

	public String getHodName() {
		return hodName;
	}

	public void setHodName(String hodName) {
		this.hodName = hodName;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	@Override
	public String toString() {
		return "DepartmentDetails [hodId=" + hodId + ", hodName=" + hodName + ", subject=" + subject + "]";
	}
	
	
    
    
    
}

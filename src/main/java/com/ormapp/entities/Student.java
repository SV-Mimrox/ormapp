package com.ormapp.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "studentmaster")
public class Student {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int stdId;
	private String stdName;
	private String stdContact;
	
	
	
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}



	public Student(int stdId, String stdName, String stdContact) {
		super();
		this.stdId = stdId;
		this.stdName = stdName;
		this.stdContact = stdContact;
	}



	public int getStdId() {
		return stdId;
	}



	public void setStdId(int stdId) {
		this.stdId = stdId;
	}



	public String getStdName() {
		return stdName;
	}



	public void setStdName(String stdName) {
		this.stdName = stdName;
	}



	public String getStdContact() {
		return stdContact;
	}



	public void setStdContact(String stdContact) {
		this.stdContact = stdContact;
	}
	
	
	

}

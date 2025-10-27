package com.ormapp.dao;

import java.io.Serializable;

import org.springframework.orm.hibernate5.HibernateTemplate;

import com.ormapp.entities.Student;

public class StudentDao {

	private HibernateTemplate hibernateTemplate;
	
	public int insert(Student student) {
		Integer result = (Integer)this.hibernateTemplate.save(student);
		return result; 
	}
}

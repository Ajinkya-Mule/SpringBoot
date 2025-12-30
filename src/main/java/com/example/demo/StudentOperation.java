package com.example.demo;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
@Component
public class StudentOperation 
{
	private JdbcTemplate jdbctemplate;
	
	
	public StudentOperation(JdbcTemplate jdbctemplate) {
		super();
		this.jdbctemplate = jdbctemplate;
	}


	public void addStudent(Student s)
	{
		String sql="insert into student values(?,?,?)";
		
		jdbctemplate.update(sql,s.getId(),s.getName(),s.getMarks());
		System.out.println("Student Inserted");
	}

}

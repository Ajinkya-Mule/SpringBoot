package com.example.demo;


import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class SpringJdbc1Application {

	public static void main(String[] args) 
	{
		ApplicationContext cont=new AnnotationConfigApplicationContext(JdbcConfig.class);
		StudentOperation ops=cont.getBean(StudentOperation.class);
		ops.addStudent(new Student(3,"Rohan",75));
	}

}

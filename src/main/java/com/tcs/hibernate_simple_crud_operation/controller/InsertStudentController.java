package com.tcs.hibernate_simple_crud_operation.controller;

import java.time.LocalDate;

import com.tcs.hibernate_simple_crud_operation.dao.StudentDao;
import com.tcs.hibernate_simple_crud_operation.entity.Student;

public class InsertStudentController {
	public static void main(String[] args) {
		Student student=new Student();
		
		student.setId(2);
		student.setName("Ankit kumar");
		student.setEmail("ankit@gmail.com");
		student.setPassword("ankit1422");
		student.setPhone(954622431);
		student.setDob(LocalDate.parse("2004-10-10"));
		
		new StudentDao().saveStudentDao(student);
		
	}
}

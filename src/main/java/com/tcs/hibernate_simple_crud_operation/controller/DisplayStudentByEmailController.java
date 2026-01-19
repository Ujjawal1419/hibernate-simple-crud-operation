package com.tcs.hibernate_simple_crud_operation.controller;

import com.tcs.hibernate_simple_crud_operation.dao.StudentDao;
import com.tcs.hibernate_simple_crud_operation.entity.Student;

public class DisplayStudentByEmailController {
 
	public static void main(String[] args) {
		Student student=new StudentDao().fetchStudentByEmailDao("ujjawal1422@gmail.com");
		
		if(student !=null) {
			System.out.println(student);
		}else {
			System.out.println("The given Email is not present");
		}
	}
}

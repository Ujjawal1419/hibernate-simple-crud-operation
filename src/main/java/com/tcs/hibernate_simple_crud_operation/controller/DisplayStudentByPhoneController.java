package com.tcs.hibernate_simple_crud_operation.controller;

import com.tcs.hibernate_simple_crud_operation.dao.StudentDao;
import com.tcs.hibernate_simple_crud_operation.entity.Student;

public class DisplayStudentByPhoneController {
     public static void main(String[] args) {
	
	Student student=new StudentDao().fetchStudentByPhoneDao(954622431);
	
	if(student!=null) {
		System.out.println(student);
	}else {
		System.out.println("Check your coode or given phone is not present");
	}
 }
}

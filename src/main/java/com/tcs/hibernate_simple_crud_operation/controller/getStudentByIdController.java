package com.tcs.hibernate_simple_crud_operation.controller;

import com.tcs.hibernate_simple_crud_operation.dao.StudentDao;
import com.tcs.hibernate_simple_crud_operation.entity.Student;

public class getStudentByIdController {
	
	public static void main(String[] args) {
		
		Student student= new StudentDao().getStudentIdDao(1);

		if(student!=null)
		{
			System.out.println(student);
		}else
		{
			System.out.println("given id is not found");
		}
	}

}



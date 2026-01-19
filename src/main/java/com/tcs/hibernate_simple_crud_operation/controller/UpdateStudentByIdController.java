package com.tcs.hibernate_simple_crud_operation.controller;

import com.tcs.hibernate_simple_crud_operation.dao.StudentDao;

public class UpdateStudentByIdController {
	public static void main(String[]args) {
		
		boolean b=new StudentDao().updateStudentByIdDao(2, "Ankit Yadav");
		String msg=b?"Upadted":"Check with your id or if id is correct check your code ";
		
		System.out.println(msg);
	}

}

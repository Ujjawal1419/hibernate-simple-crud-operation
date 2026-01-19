package com.tcs.hibernate_simple_crud_operation.controller;

import com.tcs.hibernate_simple_crud_operation.dao.StudentDao;

public class DeleteStudentByIdController {
	public static void main(String[] args) {
		boolean  b=new StudentDao().deleteStudentDao(2);
	    String msg= b?"deleted":"Check with id or if id is correct check your code";
	    System.out.println(msg);
	}

}

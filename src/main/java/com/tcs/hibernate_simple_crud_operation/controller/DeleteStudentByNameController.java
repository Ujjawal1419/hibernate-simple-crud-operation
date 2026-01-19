package com.tcs.hibernate_simple_crud_operation.controller;

import com.tcs.hibernate_simple_crud_operation.dao.StudentDao;

public class DeleteStudentByNameController {
	
	public static void main(String[] args) {
		
         boolean b= new StudentDao().deleteStudentByNameDao("Ankit Yadav ");
          
          if(b) {
        	  System.out.println("deleted");
          }else {
        	  System.out.println("check your code or given name is not present");
          }
	}

}

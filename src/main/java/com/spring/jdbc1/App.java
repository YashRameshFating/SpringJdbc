package com.spring.jdbc1;

import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.spring.jdbc1.Dao.EmpDao;
import com.spring.jdbc1.entites.Emp;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {   
    	Scanner sc=new Scanner(System.in);
    	
    	System.out.println("Program Started.....");
        ApplicationContext context=new AnnotationConfigApplicationContext(JdbcConfig.class);
    	EmpDao empDao = context.getBean("EmpDao",EmpDao.class);
    	//insertion queries
	      Emp emp=new Emp();
//	      System.out.println("Enter Emp id,name.dept.....");
//	      int id = sc.nextInt();
//	      String name = sc.next();
//	      String dept = sc.next();
//	      
//	      emp.setId(id);
//	      emp.setName(name);
//	      emp.setDept(dept);
//	      
//	    int result=empDao.insert(emp);
//        System.out.println("Emp added"+result);
	      
	    System.out.println("enter id u want to delete");
        int x=sc.nextInt();

        int result=  empDao.delete(x);
        System.out.println("data changed "+result); 
	   	System.out.println("Program Ended.....");
    }
}

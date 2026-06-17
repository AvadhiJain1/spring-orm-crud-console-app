package com.springFramework.springORM.springORM;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.springORM.dao.StudentDao;
import com.springORM.entities.Student;

public class App 
{
    public static void main( String[] args )
    {
    	ApplicationContext context=new ClassPathXmlApplicationContext("com/springFramework/springORM/springORM/config.xml");
    	StudentDao studentDao=(StudentDao)context.getBean("studentDao");
//    	Student student=new Student(102,"Riya","Agra");
//    	Student st1=studentDao.getStudent(102);
//    	System.out.print(st1);
    	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    	
    	try {
    		boolean go=true;
    		while(go){
    			System.out.println("press 1 for add new Student");
        		System.out.println("press 2 to get info of 1 student");
        		System.out.println("press 3 to get all student");
        		System.out.println("press 4 to delete the student");
        		System.out.println("press 5 to update the table");
        		System.out.println("press 6 to exit the value from the student");
        		
        		int n=Integer.parseInt(br.readLine());
        		switch(n) {
        		case 1:
        			System.out.println("Enter the id:");
        			int uid=Integer.parseInt(br.readLine());
        			System.out.println("Enter the name:");
        			String uname=br.readLine();
        			System.out.println("Enter the city:");
        			String ucity=br.readLine();
        			
        			Student student=new Student();
        			student.setId(uid);
        			student.setName(uname);
        			student.setCity(ucity);
        			
        			studentDao.insert(student);
        			
        			System.out.print("the student information is inserted");
        			
        			break;
        		case 2:
        			System.out.println("Enter the id:");
        			int inputid=Integer.parseInt(br.readLine());
        			
        			Student st1=studentDao.getStudent(inputid);
        	    	System.out.print(st1);
        			
        			break;
        		case 3:
        			List<Student> list=studentDao.getAllStudent();
        			for(Student s: list) {
        				System.out.println(s);
        			}
        			break;
        		case 4:
        			System.out.println("Enter the id:");
        			int deleteid=Integer.parseInt(br.readLine());
        			studentDao.deleteStudent(deleteid);
        			System.out.println("the id  is deleted successfully");
        			
        			break;
        		case 5:
        			System.out.println("Please enter the id which you want to change the name and city");
        			int changeid=Integer.parseInt(br.readLine());
        			System.out.println("Enter the new Name:");
        			String newName=br.readLine();
        			System.out.println("Enter the new City:");
        			String newCity=br.readLine();
        			
        			Student s1=new Student();
        			s1.setId(changeid);
        			s1.setName(newName);
        			s1.setCity(newCity);
        			break;
        		case 6:
        			System.out.println("We are out of the database");
        			go=false;
        			break;
        		}
        		
    		}
    		
    		
    		
    		
    	}catch(Exception e) {
    		System.out.println("Sorry this is invalid value. Please try again");
    		System.out.println(e.getMessage());
    		
    	}
    	System.out.println("Thank you for using the application");

    }
}

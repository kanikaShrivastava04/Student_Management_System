package app;
import java.util.*;
//import java.sql.Connection;
//import util.DBConnection; 

import dao.StudentDAO;
import model.Student;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		 Connection con = DBConnection.getConnection();
//
//	        if (con != null) {
//	            System.out.println("Database Connected Successfully");
//	        } else {
//	            System.out.println("Connection Failed");
//	        } 
		
//		   Student student = new Student(
//				   "Priya",
//			        "priya@gmail.com",
//			        "Electronics",
//			        89.0
//	        );
//
//	        // Create StudentDAO object
//	        StudentDAO dao = new StudentDAO();
//
//	        // Call addStudent() method
//	        dao.addStudent(student); 
		
		
//		StudentDAO dao = new StudentDAO();
//		dao.viewStudents(); 
		
//		StudentDAO dao = new StudentDAO();
//
//		dao.searchStudent(100);
		
//		StudentDAO dao = new StudentDAO();
//
//		dao.updateStudent(2, "Artificial Intelligence", 95.5);
//	}
//		StudentDAO dao = new StudentDAO();
//		dao.deleteStudent(2); 
		
		// Create DAO object
		StudentDAO dao = new StudentDAO();
	    // Create Scanner object
           Scanner sc = new Scanner(System.in);
	    // Print Menu
           System.out.println("========= Student Management System =========");
           System.out.println("1. Add Student");
           System.out.println("2. View Students");
           System.out.println("3. Search Student");
           System.out.println("4. Update Student");
           System.out.println("5. Delete Student");
           System.out.println("6. Exit");
           System.out.print("Enter your choice: ");
	    // Read choice 
           int choice;
           do {
          choice = sc.nextInt();

	    // Switch(choice) 
           
   switch(choice) {
   
   case 1: System.out.println( "Add Student Selected"); 
   sc.nextLine();
   System.out.println("Enter Name:");
   String name = sc.nextLine(); 
   System.out.print("Enter Email: ");
   String email = sc.nextLine();

   System.out.print("Enter Course: ");
   String course = sc.nextLine();

   System.out.print("Enter Marks: ");
   double marks = sc.nextDouble(); 
   
   Student student = new Student(name , email , course , marks);
   dao.addStudent(student);
   break;
   
   case 2:
	   dao.viewStudents();
	    break;

	case 3:
		System.out.println("Enter student ID: ");
		int id = sc.nextInt();
		dao.searchStudent(id);
	   
	    break;

	case 4: 
		System.out.println("Enter student ID: ");
		int ID = sc.nextInt();
		
		sc.nextLine();
		
		System.out.println("Enter student course: ");
		String Course = sc.nextLine();
		
		System.out.println("Enter student marks: ");
		double Marks = sc.nextDouble();
		dao.updateStudent(ID , Course , Marks);
	 
	    break;

	case 5: 
		System.out.println("Enter student id: ");
		int Id = sc.nextInt();
		dao.deleteStudent(Id);
	  
	    break;

	case 6:
	    System.out.println("Thank You!");
	    break;

	default:
	    System.out.println("Invalid Choice!");
   }
           }
           while(choice != 6);
        	   sc.close();
           
		
		
		
		
	}
}

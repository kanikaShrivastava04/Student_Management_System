package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import model.Student;
import util.DBConnection; 


/*
 * DAO (Data Access Object) class.
 * Responsible for performing CRUD
 * operations on the student table.
 */

public class StudentDAO {

	 public void addStudent(Student student) {
		 String sql = "INSERT INTO student(name, email, course, marks) VALUES (?, ?, ?, ?)";
try( 
		Connection con = DBConnection.getConnection();
		PreparedStatement ps = con.prepareStatement(sql); 
		){ 
	
		    ps.setString(1, student.getName());
		    ps.setString(2, student.getEmail());
		    ps.setString(3, student.getCourse());
		    ps.setDouble(4, student.getMarks());
		    
		    
		    int rows = ps.executeUpdate(); 
		    
		    if (rows > 0) {
		        System.out.println("Student Added Successfully!");
		    } else {
		        System.out.println("Student Not Added!");
		    } 
		    
		    
	    }catch(SQLException e) {
	    	e.printStackTrace();
	    }
	 }
	 
	 public void viewStudents() { 
		 String sql = "Select * from student";
		 
		 try( 
			Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement(sql); 
			ResultSet rs = ps.executeQuery(); 
				 ) {
			while (rs.next()) {
				
				 int id = rs.getInt("id");
				 String name = rs.getString("name");
				 String email = rs.getString("email");
				 String course = rs.getString("course");
				 double marks = rs.getDouble("marks");

				 
				 System.out.println("----------------------------------");
				    System.out.println("ID : " + id);
				    System.out.println("Name : " + name);
				    System.out.println("Email : " + email);
				    System.out.println("Course : " + course);
				    System.out.println("Marks : " + marks);
		        }
		 }
		 catch(SQLException e) {
			 e.printStackTrace();
		 }

	 } 
	 
	 public void searchStudent(int id) {
		 String sql = "Select * from student where id = ?";
		 
		 try ( 
				 Connection con = DBConnection.getConnection();
				 PreparedStatement ps = con.prepareStatement(sql);
				 ){
			         ps.setInt(1, id); 
			try ( ResultSet rs = ps.executeQuery()){
			 
			 if(rs.next()) {
				 
			 
				 int studentId = rs.getInt("id");
				 String name = rs.getString("name");
				 String email = rs.getString("email");
				 String course = rs.getString("course");
				 double marks = rs.getDouble("marks");
				 
				 System.out.println("ID : " + studentId);
				 System.out.println("Name : " + name);
				 System.out.println("Email : " + email);
				 System.out.println("Course : " + course);
				 System.out.println("Marks : " + marks);
				 System.out.println("----------------------------");
				 
			 }else {
				 System.out.println("Student Not Found");
			 }
			 
			}
		 }
		 catch(SQLException e) {
			 e.printStackTrace();
		 }
	 }
	 
	 
	 
	 //TO UPDATE THE STUDENT DATA 
	 public void updateStudent(int id, String course, double marks) { 
		 
		 String sql = "UPDATE student SET course = ?, marks = ? WHERE id = ?";
		 
		 try ( 
				 Connection con = DBConnection.getConnection();
				 PreparedStatement ps = con.prepareStatement(sql);
				 ){
			 		ps.setString(1, course);
			 		ps.setDouble(2, marks); 
			 		ps.setInt(3, id);
			 		
			 	int rows = ps.executeUpdate(); 
			 	
			 	if (rows > 0) {
			 	    System.out.println("Student Updated Successfully!");
			 	} else {
			 	    System.out.println("Student Not Found!");
			 	}
	
			 
		 }catch(SQLException e) {
			 e.printStackTrace();
		 }
	 } 
	 
	 
	 public void deleteStudent(int id) { 
		 
		 String sql = "Delete From student where id = ?";
		 
		 try( 
				 Connection con = DBConnection.getConnection();
				 PreparedStatement ps = con.prepareStatement(sql);
				 ) {
			
			 ps.setInt(1,id);
			 
			 int rows = ps.executeUpdate();
			 
			 if(rows>0) {
				 System.out.println("Student Deleted Successfully!");
			 }else {
				 System.out.println("Student not found!");
			 }
			 
		 }catch(SQLException e) {
			 e.printStackTrace();
		 }
	 }
	 
	 
	 
	 
	 
}

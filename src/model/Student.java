package model;

/*
 * Model class representing a Student.
 * It stores student information such as
 * id, name, email, course and marks.
 */

public class Student {
	
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", email=" + email + ", course=" + course + ", marks=" + marks
				+ "]";
	}


	private int id;
	private String name;
	private String email;
	private String course;
	private double marks;

	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public double getMarks() {
		return marks;
	}
	public void setMarks(double marks) {
		this.marks = marks;
	}
	
	public Student() {

	}
	public Student(String name, String email, String course, double marks) {
		
		this.name = name;
		this.email = email;
		this.course = course;
		this.marks = marks;
	} 
	
	
	
	
}

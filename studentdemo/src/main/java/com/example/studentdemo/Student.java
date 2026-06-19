package com.example.studentdemo;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name="student")
public class Student {
	
	@Id
	//@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@NotBlank(message="Name cannot be empty")
	private String name;
	
	@NotBlank(message="Email cannot be empty")
	@Email(message="Email must be valid")
	private String email;
	
	@NotBlank(message="Course cannot be empty")
	private String course;
	
	@Min(value=18,message="Age must be above 18")
	@Max(value=99,message="Age must be below 99")
	private int age;

	
	
	public Student() {
	}

	public Student(int id, String name, String email, String course, int age) {
		this.id = id;
		this.name = name;
		this.email = email;
		this.course = course;
		this.age = age;
	}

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

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}
	
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", email=" + email + ", course=" + course + ", age=" + age
				+ "]";
	}
}

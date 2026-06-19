package com.example.employeedemo;

import jakarta.persistence.*;
import java.time.*;


@Entity
@Table(name="employee")
public class Employee {
	
	@Id
	private int id;
	
	private String name;
	
	private String dept;
	
	private double sal;
	
	private LocalDate joiningDate;

	public Employee() {
		
	}

	public Employee(int id, String name, String dept, double sal, LocalDate joiningDate) {
		super();
		this.id = id;
		this.name = name;
		this.dept = dept;
		this.sal = sal;
		this.joiningDate = joiningDate;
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

	public String getDept() {
		return dept;
	}

	public void setDept(String dept) {
		this.dept = dept;
	}

	public double getSal() {
		return sal;
	}

	public void setSal(double sal) {
		this.sal = sal;
	}

	public LocalDate getJoiningDate() {
		return joiningDate;
	}

	public void setJoiningDate(LocalDate joiningDate) {
		this.joiningDate = joiningDate;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", dept=" + dept + ", sal=" + sal + ", joiningDate="
				+ joiningDate + "]";
	}
	
	
	
}

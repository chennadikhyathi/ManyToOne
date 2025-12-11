package com.kodnest.ManyToOne;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
@Entity
@Table
public class EmployeeDetails {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   int id;
   @Column
   String empname;
   @ManyToOne
   @JoinColumn(name = "depId")
   Department department;

	public EmployeeDetails() {
		super();
		// TODO Auto-generated constructor stub
	}

	public EmployeeDetails(int id, String empname, Department department) {
		super();
		this.id = id;
		this.empname = empname;
		this.department = department;
	}

	public EmployeeDetails(String empname, Department department) {
		super();
		this.empname = empname;
		this.department = department;
	}

	public EmployeeDetails(String empname) {
		super();
		this.empname = empname;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getEmpname() {
		return empname;
	}

	public void setEmpname(String empname) {
		this.empname = empname;
	}

	public Department getDepartment() {
		return department;
	}

	public void setDepartment(Department department) {
		this.department = department;
	}

	@Override
	public String toString() {
		return "EmployeeDetails [id=" + id + ", empname=" + empname + ", department=" + department + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(department, empname, id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		EmployeeDetails other = (EmployeeDetails) obj;
		return Objects.equals(department, other.department) && Objects.equals(empname, other.empname) && id == other.id;
	}
	
}

package com.kodnest.ManyToOne;

import java.util.List;
import java.util.Objects;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
@Entity
@Table
public class Department {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
	@Column
	String depname;
	@OneToMany(mappedBy = "department", cascade = CascadeType.ALL)
	List<EmployeeDetails> employees;

	public Department() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Department(int id, String depname, List<EmployeeDetails> employees) {
		super();
		this.id = id;
		this.depname = depname;
		this.employees = employees;
	}

	public Department(String depname, List<EmployeeDetails> employees) {
		super();
		this.depname = depname;
		this.employees = employees;
	}

	public Department(String depname) {
		super();
		this.depname = depname;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getDepname() {
		return depname;
	}

	public void setDepname(String depname) {
		this.depname = depname;
	}

	public List<EmployeeDetails> getEmployees() {
		return employees;
	}

	public void setEmployees(List<EmployeeDetails> employees) {
		this.employees = employees;
	}

	@Override
	public String toString() {
		return "Department [id=" + id + ", depname=" + depname + ", employees=" + employees + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(depname, employees, id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Department other = (Department) obj;
		return Objects.equals(depname, other.depname) && Objects.equals(employees, other.employees) && id == other.id;
	}
	
}

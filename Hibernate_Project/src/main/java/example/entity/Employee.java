package example.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Employee_Master")

public class Employee {
	@Id
	@Column(name = "emp_no")
	private Integer emoNo;
	@Column(name = "emp_name", length = 30)
	private String name ;
	@Column(name = "emp_sal" , length = 30)
	private float salary;

	public Employee() {
		// TODO Auto-generated constructor stub
	}

	public Employee(Integer emoNo, String name, float salary) {
		super();
		this.emoNo = emoNo;
		this.name = name;
		this.salary = salary;
	}

	public Integer getEmoNo() {
		return emoNo;
	}

	public void setEmoNo(Integer emoNo) {
		this.emoNo = emoNo;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public float getSalary() {
		return salary;
	}

	public void setSalary(float salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Employee [emoNo=" + emoNo + ", name=" + name + ", salary=" + salary + "]";
	}

}

package com.jspider.Employee.app.dto;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity(name = "EMP")            // for the same name in table and java application
public class Employee 
{
	@Id
	@Column(name = "EMPNO")          // @column=annotations --- annotations having attributes --name is a attribute
	private int employeeId;
	@Column(name = "ENAME")
	private String employeeName;
	@Column(name = "JOB")
	private String designation;
	@Column(name = "HIREDATE")
	private String hiredate;
	@Column(name = "MGR")
	private Integer managerId;
	@Column(name = "SAL")
	private double salary;
	@Column(name = "COMM")
	private Double commission;
	
	public int getEmployeeId()
	{
		return employeeId;
	}
	public void setEmployeeId(int employeeId) 
	{
		this.employeeId = employeeId;
	}
	public String getEmployeeName() 
	{
		return employeeName;
	}
	public void setEmployeeName(String employeeName)
	{
		this.employeeName = employeeName;
	}
	public String getDesignation()
	{
		return designation;
	}
	public void setDesignation(String designation)
	{
		this.designation = designation;
	}
	public String getHiredate() 
	{
		return hiredate;
	}
	public void setHiredate(String hiredate)
	{
		this.hiredate = hiredate;
	}
	public Integer getManagerId() 
	{
		return managerId;
	}
	public void setManagerId(Integer managerId) 
	{
		this.managerId = managerId;
	}
	public double getSalary() 
	{
		return salary;
	}
	public void setSalary(double salary)
	{
		this.salary = salary;
	}
	public Double getCommission()
	{
		return commission;
	}
	public void setCommission(Double commission) 
	{
		this.commission = commission;
	}
	

}

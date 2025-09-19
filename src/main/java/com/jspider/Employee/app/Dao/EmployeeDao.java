package com.jspider.Employee.app.Dao;

import com.jspider.Employee.app.dto.Employee;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class EmployeeDao
{
	public static void insertEmployee(int employeeId,String employeeName,String designation,String hiredate,Integer managerId,double salary,Double commission)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
		EntityManager manager = factory.createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		
		Employee employee=new Employee();
		employee.setEmployeeId(employeeId);
		employee.setEmployeeName(employeeName);
		employee.setDesignation(designation);
		employee.setHiredate(hiredate);
		employee.setManagerId(managerId);
		employee.setSalary(salary);
		employee.setCommission(commission);
		
		transaction.begin();
		manager.persist(employee);
		transaction.commit();
	}

}

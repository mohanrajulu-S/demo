package com.jspider.Employee.app;

import com.jspider.Employee.app.Dao.EmployeeDao;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class App 
{
    public static void main(String[] args)
    {
    	//EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
    	EmployeeDao.insertEmployee(7654,"MARTIN","SALESMAN","28-SEP-81",7698,1250,1400.00);
    	EmployeeDao.insertEmployee(7698,"BLAKE","MANAGER","01-MAY-81",7839,2850,null);
    	EmployeeDao.insertEmployee(7782,"CLARK","MANAGER","09-JUN-81",7839,2450,null);
    	EmployeeDao.insertEmployee(7788,"SCOTT","ANALYST","19-APR-87",7566,3000,null);
    	EmployeeDao.insertEmployee(7839,"KING","PRESIDENT","22-FEB-81",null,5000,null);
    	EmployeeDao.insertEmployee(7844,"TURNER","SALESMAN","08-SEP-81",7698,1500,null);
    	EmployeeDao.insertEmployee(7876,"ADAMS","CLERK","23-MAY-87",7788,1100,null);
    	EmployeeDao.insertEmployee(7900,"JAMES","CLERK","03-DEC-81",7698,950,null);
    	EmployeeDao.insertEmployee(7902,"FORD","ANALYST","03-DEC-81",7566,3000,null);
    	EmployeeDao.insertEmployee(7934,"MILLER","CLERK","23-JAN-82",7782,1300,null);


       
    }
}

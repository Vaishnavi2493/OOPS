package com.encapsulation1;

public class Employee
{
	private int id;
	private String name;
	private Double salary;
	private String department;
	private String gender;
	private String address;
	//getter and setter for id
	public void setId(int Id)
	{
		this.id=Id;
	}
	public int getId()
	{
		return id;
	}
	
	//getter and setter for name
	public void setName(String Name)
	{
		this.name=Name;
	}
	public String getName()
	{
		return name;
	}
	
	//getter and setter for salary
	public void setSalary(Double Salary)
	{
		this.salary=Salary;
	}
	public Double getSalary()
	{
		return salary;
	}
	
	//getter and setter for Department
	public void setDepartment(String Dept)
	{
		this.department=Dept;
	}
	public String getDepartment()
	{
		return department;
	}
	
	//getter and setter for gender
	public void setGender(String Gender)
	{
	this.gender=	Gender;
	}
	public String getGender()
	{
		return gender;
	}
	
	//getter and setter for address
	public void setAddress(String Address)
	{
		this.address=Address;
	}
	public String getAddress()
	{
		return address;
	}

}

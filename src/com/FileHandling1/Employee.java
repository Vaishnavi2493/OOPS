package com.FileHandling1;

public class Employee
{
	
	    private int id;
		private String name;
		private String address;
	    private int age;
	    private Double salary;
	    
	    public void setId(int id)
	    {
	    	this.id=id;
	    }
	    public void setName(String name)
	    {
	    	this.name=name;
	    }
	    public void setAddress(String address)
	    {
	    	this.address=address;
	    }
	    public void setAge(int age)
	    {
	    	this.age=age;
	    }
	    public void setSalary(double salary)
	    {
	    	this.salary=salary;
	    }

	    
	    public int getId()
	    {
	    	return id;
	    }
	    public String getName()
	    {
	    	return name;
	    }
	    public String getAddress()
	    {
	    	return address;
	    }
	    public int getAge()
	    {
	    	return age;
	    }
	    public double getSalary()
	    {
	    	return salary;
	    }
}

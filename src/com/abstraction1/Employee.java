package com.abstraction1;

public abstract class Employee 
{
	String name;
	Double salary;
	
	Employee(String name,Double salary)
	{
		this.name=name;
		this.salary=salary;
	}
	abstract void calculatebonous();
	

}

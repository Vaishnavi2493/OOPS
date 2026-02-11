package com.abstraction1;

public class Manager extends Employee
{
	Manager(String name,Double salary)
	{
		super(name,salary);
	}
	
	void calculatebonous()
	{
		System.out.println("Manager Total Salary With Bonous: " +(salary*0.30));
	}

}

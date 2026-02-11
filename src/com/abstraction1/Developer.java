package com.abstraction1;

public class Developer extends Employee
{
	Developer(String name,Double salary)
	{
		super(name,salary);
	}
	@Override
	void calculatebonous()
	{
		System.out.println("Developer Total Salary With Bonous " +(salary*0.20));
	}
	
	public static void main(String args[])
	{
	Employee dev=new Developer("Vaishnavi",90000.0);
	dev.calculatebonous();
	
	Employee man=new Manager("Asmita",80000.0);
	man.calculatebonous();
	}

}

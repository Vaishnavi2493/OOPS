package com.encapsulation1;

public class Test extends Employee
{
	public static void main(String args[])
	{
		System.err.println("Employee Info....");
		
		Test t=new Test();
		t.setId(101);
		System.out.println("ID: " +t.getId());
		
		t.setName("Suyash");
		System.out.println("Name: " +t.getName());
		
		t.setSalary(90000.0);
		System.out.println("Salary: " +t.getSalary());
		
		t.setDepartment("Developer");
		System.out.println("Department: " +t.getDepartment());
		
		t.setGender("Male");
		System.out.println("Gender: " +t.getGender());
		
		t.setAddress("Pune");
		System.out.println("Address: " +t.getAddress());
		
	}

}

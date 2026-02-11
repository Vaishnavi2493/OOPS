package com.compile;

public class Student
{
	
	void studentinfo(String name)
	{
		System.out.println("Name: " +name);
	}
	
	void studentinfo(String name,int age)
	{
		System.out.println("Name: " +name);
		System.out.println("Age: " +age);
	}
	
	void studentinfo(String name,int age,Double percentage)
	{
		System.out.println("Name: " +name);
		System.out.println("Age: " +age);
		System.out.println("Percentage: " +percentage);
	}
	
	public static void main(String args[])
	{
		Student s1=new Student();
		
		s1.studentinfo("Amsita");
		System.out.println("=======================");
		s1.studentinfo("Vaishnvi",19);
		System.out.println("=======================");
		s1.studentinfo("Vedanti",20,87.20);
		System.out.println("=======================");
	}
	

}

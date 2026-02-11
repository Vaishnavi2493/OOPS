package com.encapsulation2;

public class Demo extends Student
{
	public static void main(String args[])
	{
	System.err.println("Student Info.....");
	
	Student s1=new Student();
	s1.setId(101);
	System.out.println("Id: " +s1.getId());
	
	s1.setName("Mudra");
	System.out.println("Name: " +s1.getName());
	
	s1.setMarks(97.45);
	System.out.println("Marks: " +s1.getMarks());
	
	s1.setStandard("B.Tech");
	System.out.println("Standard: " +s1.getStandard());
	
	s1.setMobileno("9022154508");
	System.out.println("Mobile No: " +s1.getMobileno());
	
	

}
}

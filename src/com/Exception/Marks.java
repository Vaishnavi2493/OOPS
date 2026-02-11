package com.Exception;
import java.util.Scanner;
public class Marks
{
	void student()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Student Marks: ");
		int marks=sc.nextInt();
		 if(marks<=100 && marks>=0)
		 {
			 System.out.println("Student's Marks:" +marks);
		 }
		 else
		 {
			 throw new MarksOutOfRangeexception("Student's Marks Is not Valid");
		 }
	}
	public static void main(String args[])
	{
		Marks m=new Marks();
		try
		{
		m.student();
		}
		catch(MarksOutOfRangeexception e)
		{
			System.out.println(e.getMessage());
		}
		 
		 
	}

}

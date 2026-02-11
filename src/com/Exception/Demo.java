package com.Exception;

public class Demo 
{
	public static void main(String args[])
	{
		int a[]= {10,20,30,40,50};
		System.out.println("Array");
		try
		{
		System.out.println(a[10]);
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
		System.out.println(e.getMessage());
		}
		System.out.println("Good Afternnoon...");
		System.out.println("In Few days We Are Completed Our Core Java Syllabus");
		

		
//		System.out.println("Good Morining");
//		try {
//		System.out.println(10/0);
//		}
//		catch(ArithmeticException e)
//		{
//			System.out.println("Do Not Divisible By Zero");
//		}
//		System.out.println("Welcome");
//		System.out.println(10+10);
//		System.out.println("Heyy Guys...");
//		System.out.println("How Are Youu");
//		System.out.println("Thank You...");
	}
	
}

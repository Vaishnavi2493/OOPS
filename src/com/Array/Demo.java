package com.Array;

import java.util.Scanner;

public class Demo
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		////Boolean Array Elements////
		 boolean arr[]=new boolean[5];
		 System.out.println("Enter Array Elements....");
		 for(int i=0;i<arr.length;i++)
		 {
			 System.out.println("Value At Index: " +i);
			 arr[i]=sc.nextBoolean();
		 }
		 
		 System.out.println("Array Elements Are....");
		 for (int i = 0; i < arr.length; i++)
		 {
			System.out.println("Value At Index: " +i+ " : " +arr[i]);
		}
		 
		
		
		////char Array Elements////
//		 char arr[]=new char[5];
//		 System.out.println("Enter Array Elements....");
//		 for(int i=0;i<arr.length;i++)
//		 {
//			 System.out.println("Value At Index....." +i);
//			arr[i]=sc.next().charAt(0); 
//		 }
//		 
//		 System.out.println("Array Elements Are....\n");
//		 for (int i = 0; i < arr.length; i++)
//		{
//		    System.out.println("Value At Index: " +i+ " : " +arr[i]);	
//		}
		 
		 
		
		////double array Elements////
//		double salary[]=new double[5];
//		 System.out.println("Enter Array Elements....");
//		 for(int i=0;i<salary.length;i++)
//		 {
//			 System.out.println("Value At Index..." +i);
//			 salary[i]=sc.nextDouble();
//		}
//		 
//		 System.out.println("Array Elements Are....\n");
//		 
//		 for(int i=0;i<salary.length;i++)
//		 {
//			 System.out.println("Value at Index: " +i+ " : "   +salary[i]);
//		 }
//		 
		 
		 
		////String Array Elements////
//		String name[]=new String[5];
//		
//		System.out.println("Enter Names: ");
//		for(int i=0;i<name.length;i++)
//		{
//			System.out.println("Value for index: " +i);
//			name[i]=sc.next();
//		}
//		
//		System.out.println("Array Elements Are....\n");
//		
//		for(int i=0;i<name.length;i++)
//		{
//			System.out.println("Value Index at: " +i+ ":" +name[i]);
//		}
		
		////integers array elements////
//		int [] marks; //declaration
		
//		marks=new int[5]; //initialization
		
//		int marks[]=new int[5];
//		
//		System.out.println("Enter Array Elements....");
//		for(int i=0;i<=4;i++)
//		{
//			System.out.println("Value At Index: "+i);
//		     marks[i]=sc.nextInt();
//		}
//	
//		System.out.println("Array Elements are.....\n");
//		for(int i=0;i<=4;i++)
//		{
//			System.out.println("Value At Index: " +i+ ":" +marks[i]);
//			System.out.println(marks[i]);
//		}
		}

}

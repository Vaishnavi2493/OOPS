package com.Exception;
import java.util.Scanner;

public class Test
{
	public static void main(String args[])
	{
		
		///Compile time exception///    
//		FileNotFoundException
//		SQLException
	  //IO Exception
	 //Interpretted Exception
		
		
//		////InputMismatchException////
//		Scanner sc=new Scanner(System.in);
//		System.out.println("Enter your Age...");
//		try 
//		{
//	     int age=sc.nextInt();
//		}catch(InputMismatchException e)
//		{
//			System.out.println(e.getMessage());
//		}
		
		
       ////NullPointerException////
		String name="Vaishnvi";
		name=null;
		try
		{
		System.out.println(name.length());
		}
		catch(NullPointerException e)
		{
			System.out.println(e.getMessage());
		}
		System.out.println("Full Stack Java...With Ai");
//		
		
		///ArithematicException///
//       System.out.println("Hie...");
//       try {
//       System.out.println(10/0);
//       }catch(ArithmeticException e)
//       {
//    	   System.out.println(e.getMessage());
//       }
//       System.out.println("Good Afternoon");
//       System.out.println("Heyy Sakunde Family...");
		
	///ArrayIndexOutofBoundsException///	
//	int arr[]= {1,2,3,4,5,6};
//	
//	try {
//	System.out.println(arr[8]);
//	}
//	catch(ArrayIndexOutOfBoundsException e)
//	{
//	System.out.println(e.getMessage());
//	}
//  System.out.println("Beautiful...");
	
	}
}

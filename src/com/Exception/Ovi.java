package com.Exception;
import java.util.Scanner;
public class Ovi
{
	void checkage()
	{
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter Your Age: ");
	int age=sc.nextInt();
	
	if(age>=18)
	{
		System.out.println("Eligible For Driving...");
	}
	else
	{
		throw new AgeNotValidException("Age Not Valid for Driving");
	}
	}
	
	public static void main(String args[])
	{
		Ovi o=new Ovi();
		try
		{
		o.checkage();
		}
		catch(AgeNotValidException e)
		{
			System.out.println(e.getMessage());
		}
		
	}

}

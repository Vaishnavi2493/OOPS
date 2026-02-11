package com.Array;

import java.util.Scanner;

public class Test 
{
	public static void main(String args[])
	{
	
	Scanner sc=new Scanner(System.in);
	////Take integers Array With Size 5 and print only min numbers from that array////
	   int arr[]=new int[5];
	   int i;
	
	   System.out.println("Enter 5 Array Elements....");
	   for(i=0;i<5;i++)
	   {
		   System.out.println("Value At Index: " +i);
		   arr[i]=sc.nextInt();
	   }
	   
	   System.out.println("Array Elements Are....");
	   int min=arr[0];
	   for(i=0;i<5;i++)
	   {
		   if(arr[i]<min)
		   {
			  min=arr[i];
			   
		   }
	   }
	   System.out.println("Minimum Numbers In The Array: " +min);
	
	
    ////	Take integers Array With Size 5 and print only max numbers from that array////
//	int num[]=new int[5];
//	int i;
//	int max=0;
//	System.out.println("Enter 5 Array Elements....");
//	for( i=0;i<5;i++)
//	{
//		System.out.println("Value At Index: " +i);
//		num[i]=sc.nextInt();
//	}
//	System.out.println("Array Elements Are...");
//	for(i=0;i<5;i++)
//	{
//		System.out.println(num[i]);
//		if(num[i]>max)
//		{
//			max=num[i];
//		}
//	}
//	System.out.println("Maximum Number Is: " +max);
//	
//	
	
	
////Take integers Array With Size 5 and do the addition of only Odd numbers////
//	 int odd[]=new int[5];
//	 int i;
//	 int sum=0;
//	 System.out.println("Enter 5 Array Elements: ");
//	  for(i=0;i<5;i++)
//	  {
//		  System.out.println("Value At Index: " +i);
//		  odd[i]=sc.nextInt();
//	  }
//	  
//	  System.out.println("Odd Numbers...");
//	  for(i=0;i<5;i++)
//	  {
//		  if(odd[i]%2!=0)
//		  {
//			  System.out.println(odd[i]);
//			  sum+=odd[i];
//		  }
//	  }
//	  System.out.println("Addition Of Odd Numbers In Array: " +sum);
//	  
//	 
	
	
	
	
	////Take integers Array With Size 5 and do the addition of only even numbers////
//	 int arr[]=new int[5];
//	 int i;
//	 int sum=0;
//	 System.out.println("Enter 5 Array Elements....");
//	 for(i=0;i<5;i++)
//	 {
//		 System.out.println("Value At Index: " +i);
//		 arr[i]=sc.nextInt();
//		
//	 }
//	 
//	 System.out.println("Even Numbers....");
//	 for(i=0;i<5;i++)
//	 {
//		if(arr[i]%2==0)
//		{
//			sum+=arr[i];
//			System.out.println(arr[i]);
//		}
//	 }
//	 System.out.println("Addition Of Even Numbers In Array: " +sum);
//	 
//	 
//	 
	 
	////take 5 Numbers From User And Print Only Odd numbers////
//	int arr[]=new int[10];
//	int i;
//	
//	System.out.println("Enter 5 Array Elements....");
//	for(i=0;i<5;i++)
//	{
//		System.out.println("Value At Index: " +i);
//		arr[i]=sc.nextInt();
//	}
//	
//	System.out.println("Odd Numbers From Array....");
//	for ( i = 0; i < arr.length; i++) 
//	{
//		if(arr[i]%2!=0)
//		{
//			System.out.println(arr[i]);
//			
//		}	
//	}

	
	////Take 5 Numbers From User And Print Only Even Numbers////
	
//	int arr[]=new int[5];
//	 System.out.println("Enter 5 Array Elements....");
//	int i;
//	System.out.println("Enter Array Elements....");
//	for( i=0;i<5;i++)
//	{
//		arr[i]=sc.nextInt();
//		System.out.println("Value At Index: " +i);
//		
//	}
//	System.out.println("Even Numbers Are....");
//	
//	for ( i = 0; i < arr.length; i++)
//	{
//		if(arr[i]%2==0)
//		{
//			System.out.println(arr[i]);
//		}
//		
//	}
//	
//	
	
	////Take 5 Numbers From User And Do Addition////
//		int num[]=new int[5];
//		 int sum=0;
//		System.out.println("Enter 5 Array Elements: ");
//		
//		for(int i=0;i<5;i++)
//		{
//			System.out.println("Value At Index:" +i);
//			num[i]=sc.nextInt();
//			sum+=num[i];
//		}
//			System.out.println("Sum Of Numbers: " +sum);
//	
	}

}

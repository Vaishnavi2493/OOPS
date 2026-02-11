package com.abstraction3;

public class Clothes extends Product
{
	Clothes(String name,Double price)
	{
		super(name,price);
	}
	void display()
	{
		System.out.println("Brand Name: " +name);
		System.out.println("Price: " +price);

	 }
	
	
	public static void main(String args[])
	{
		Product grocery=new Grocery("Suger",40.0);
		grocery.display();
		
		System.out.println("=======================");
		
		Product clothes=new Clothes("T-shirt",250.0);
		clothes.display();
	}

}

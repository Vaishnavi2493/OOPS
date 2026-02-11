package com.abstraction3;

public class Grocery extends Product
{
	Grocery(String name,Double price)
	{
		super(name,price);
	}
	void display()
	{
		System.out.println("Grocery Name: " +name);
		System.out.println("Grocery Price: " + price + "kg");
	}
	
}

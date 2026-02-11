package com.abstraction3;

public abstract class Product 
{
	String name;
	Double price;
	Product(String name,Double price)
	{
		this.name=name;
		this.price=price;
	}
	
	abstract void display();

}

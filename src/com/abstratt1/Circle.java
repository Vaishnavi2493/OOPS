package com.abstratt1;

public class Circle extends Shape
{
	int length=9;
	int breadth=8;
	
	@Override
	 void area()
	{
		System.out.println("Area Of Rectangle: " +(length*breadth));
	}
	public static void main(String args[])
	{
	Shape c=new Circle();
		c.area();
		
		Shape r=new Rectangle();
		r.area();
		
		
	}
}

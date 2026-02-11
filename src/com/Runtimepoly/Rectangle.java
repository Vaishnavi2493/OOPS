package com.Runtimepoly;

public class Rectangle extends Shape
{
	Double length,breadth;
	
	Rectangle(Double length,double breadth)
	{
		this.length=length;
		this.breadth=breadth;
	}
	@Override
	void area()
	{
	double result=length*breadth;
	System.out.println("Area Of Rectangle: " +result);
	}
	
	public static void main(String args[])
	{
		Shape s=new Shape();
		
		Circle c=new Circle(3.0);
		c.area();
		
		Rectangle r=new Rectangle(6.0,8);
		r.area();
	}

}

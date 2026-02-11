package com.Runtimepoly;

public class Circle extends Shape
{
	Double radius;
	Circle(Double radius)
	{
		this.radius=radius;
	}
	
	@Override
	void area()
	{
		Double result=3.14*radius*radius;
		System.out.println("Area Of circle: " +result);
	}

}

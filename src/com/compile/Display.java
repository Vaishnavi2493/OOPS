package com.compile;

public class Display
{
	void show(int number)
	{
		System.out.println(number);
	}
	void show(String message)
	{
		System.out.println(message);
	}
	double show(double value)
	{
		return value;
	}
	
	public static void main(String args[])
	{
		Display d=new Display();
		d.show(101);
		d.show("Vaisnavi");
		d.show(90);
	}

}

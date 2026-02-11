package com.abstraction2;

public class Honda extends Bike
{
	Honda(String name)
	{
		super(name);
	}
	
	void start()
	{
		System.out.println("Honda Starts With Start");
	}
	void stop()
	{
		System.out.println("Honda Stop Using Dics Breaks");
	}

}

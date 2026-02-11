package com.abstraction2;

public abstract class Bike 
{
	String name;
	Bike(String name)
	{
		this.name=name;
	}
	
	abstract void start();
	abstract void stop();

}

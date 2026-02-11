package com.abstraction2;

public class RoyalEnfield extends Bike
{
	
	RoyalEnfield(String name)
	{
		super(name);
	}
	void start()
	{
		System.out.println("RoyalEnfield Starts With Kick Start");
	}
	void stop()
	{
		System.out.println("RoyalEnfield Stop With Dual Abc break");
	}
	
	public static void main(String args[])
	{
		Bike honda=new Honda("Honda Shine");
		honda.start();
		honda.stop();
		
		System.out.println("========================");
		
		Bike royal=new RoyalEnfield("Royal Classic 350");
		royal.start();
		royal.stop();
	}

}

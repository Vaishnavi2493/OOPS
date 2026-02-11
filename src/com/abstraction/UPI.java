package com.abstraction;

public class UPI extends Payment
{
	void pay()
	{
		System.out.println("Payment With UPI");
	}
	public static void main(String args[])
	{
	
	Payment upi=new UPI();
	upi.pay();
	
	Payment cash=new Cash();
	cash.pay();
	
	
	}
	
	

}

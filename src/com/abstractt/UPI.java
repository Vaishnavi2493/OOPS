package com.abstractt;

public class UPI extends Payment
{
	
	void pay()
	{
		System.out.println("Payment via UPI");
	}
	
	public static void main(String[] args)
	{
	UPI u=new UPI();
	u.pay();
	
	Debit d=new Debit();
	d.pay();
	
	Credit c=new Credit();
	c.pay();
	}

}

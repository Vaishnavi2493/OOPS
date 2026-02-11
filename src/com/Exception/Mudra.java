package com.Exception;
import java.util.Scanner;
public class Mudra 
{
	void withdraw()
	{
	Scanner sc=new Scanner(System.in);
	double bankbalance=100000.0;
	System.out.println("Enter Withdraw Amount...");
    double withdrawamount=sc.nextDouble();
	
	if(bankbalance>=withdrawamount)
	{
		System.out.println("Balance: " +(bankbalance-=withdrawamount));
	}
	else
	{
		throw new InsufficantBalanceException("Insufficant BankBalance");
	}
	}
	
	public static void main(String args[])
	{
		Mudra m=new Mudra();
		try
		{
		m.withdraw();
		}
		catch(InsufficantBalanceException e)
		{
			System.out.println(e.getMessage());
		}
	}

}

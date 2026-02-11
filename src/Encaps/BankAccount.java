package Encaps;

public class BankAccount 
{
	private double accountnumber;
	private String holdername;
	private double balance;
	
	public void setAccountNumber(double accountnumber)
	{
		this.accountnumber=accountnumber;
	}
	double getAccountNumber()
	{
		return accountnumber;
	}
	
	public void setHolderName(String holdername)
	{
		this.holdername=holdername;
	}
	public String HolderName()
	{
		return holdername;
	}
	
	public void setBalance(double balance)
	{
		
		
		if(balance>0)
		{
			this.balance=balance;
		}
		System.out.println("Enter Invalid Balance");
	}
	public double getBalance()
	{
		return balance;
	}
	
	public void deposit(double amount)
	{
		if(amount>0)
		{
			balance=balance+=amount;
			System.out.println("Sucessfully Deposit amount: " +balance);
		}
		else
		{
			System.out.println("Invalid deposit Amount");
		}
	}
		
		public void withdraw(double amount)
		{
			if(amount>0 || amount<balance)
			{
				balance=balance-=amount;
				System.out.println("Sucessfullt Withdraw amount: " +balance);
			}
			else
			{
			System.out.println("Insufficant Amount");	
			}
		}
		
	}



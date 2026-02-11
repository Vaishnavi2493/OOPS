package Encaps;

public class Test extends BankAccount
{
	public static void main(String args[])
	{
		Test t1=new Test();
		
		t1.deposit(10000);
		t1.withdraw(1000);
		
		t1.setAccountNumber(249787.8);
		System.out.println("AccountNUmber: " +t1.getAccountNumber());
		
		t1.setHolderName("Vaishnavi");
		System.out.println("Holder Name: " +t1.HolderName());
		
		t1.setBalance(-78088);
		System.out.println("Balance: " +t1.getBalance());
	}

	

	

}

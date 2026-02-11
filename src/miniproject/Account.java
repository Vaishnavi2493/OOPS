package miniproject;

public class Account
{
private String atmpin;
private double accountbalance;

public void setAtmPin(String atmpin)
{
	this.atmpin=atmpin;
}
public String getAtmPin()
{
	return atmpin;
}

public void setAccountBalance(double accountbalance)
{
	this.accountbalance=accountbalance;
}
public double getAccountBalance()
{
	return accountbalance;
}

public boolean checkpin(String pin)
{
	if(pin==atmpin)
	{
		return true;	
	}
	return false;
	
}







}

package miniproject;

public class Demo extends Account
{
public static void main(String[] args) 
{
	Demo d=new Demo();
	d.setAtmPin("Omkar@123");
	System.out.println("ATMPIN: " +d.getAtmPin());
	
	d.setAccountBalance(678687);
	System.out.println("Account Balance: " +d.getAccountBalance());
	
	d.checkpin("Omii2424");
	
}
}

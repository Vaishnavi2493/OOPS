package com.encapsulation;

public class Test 
{
	public static void main(String args[])
	{
		
		Instagram i=new Instagram();
		
		i.setUsername("Vaishnavi");
		System.out.println("Email: "+i.getUsername());
		
		i.setPassword("Vaishu2493");
		System.out.println("Password: "+ i.getPassword());
		
		i.setEmail("sakundevaishnvi44@gmail.com");
		System.out.println("Username:"+i.getEmail());
		
		System.out.println("========================");
		
		i.setUsername("Asmita");
		System.out.println("Username:" +i.getUsername());
		
		i.setPassword("Asmii");
		System.out.println("Password: " +i.getPassword());
		
		i.setEmail("sakundeasmita@10");
		System.out.println("Email: " +i.getEmail());
	}

}

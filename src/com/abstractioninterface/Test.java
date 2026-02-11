package com.abstractioninterface;

public interface Test 
{
	int age=8; //By Deafult  Public Static final
	public abstract void login();
	public abstract void add();
	
	static void show()
	{
		System.out.println("Static Method");
	}
	
	default void display()
	{
		set();
		System.out.println("Default Method");
	}
	
	private void set()
	{
		System.out.println("Private Method");
	}
	

}
	
	


//Test()
//{
//
//} Interface Can not contain Interface

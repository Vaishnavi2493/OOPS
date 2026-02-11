package com.abstractioninterface;

public class Vaishh implements Test2
{
	//Test2
public void bark()
{
	System.out.println("Dog Is Barking");
}
public void meow()
{
System.out.println("Cat Is Meowing");
}
//Test1
public void fun()
{
	System.out.println("Fun Method");
}
//Test
public void login()
{
	System.out.println("Login Method");
}

public void add()
{
	System.out.println("Add Method");
}
public static void main(String args[])
{
	Vaishh v=new Vaishh();
	v.bark();
	v.meow();
	v.fun();
	v.login();
	v.add();
}

}

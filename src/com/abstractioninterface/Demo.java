package com.abstractioninterface;

public class Demo implements Test,Test1,Test2
{
public void login()
   {
	System.out.println("This Is Login Method");
   }

public void add()
{
	System.out.println("This Method Is A Add");
}

public void fun()
{
	System.out.println("This Is a Fun Method");
}

public void bark()
{
	System.out.println("Dog Is Barking");
}

public void meow()
{
	System.out.println("Cat Is Meowing");
}

public static void main(String args[])
{
	System.out.println(Test.age);
	Test.show();
	Demo d=new Demo();
	d.login();
	d.add();
	d.display();	
	d.fun();
	d.bark();
	d.meow();
}
}


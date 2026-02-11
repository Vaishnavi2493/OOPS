package com.encapsulation2;

public class Student 
{
	private int id;
	private String name;
	private double marks;
	private String standard;
	private String mobile_no;
	
	//getter & setter for Id
	public void setId(int Id)
	{
		this.id=Id;
	}
	public int getId()
	{
		return id;
	}
	
	//getter & setter for name
	public void setName(String Name)
	{
		this.name=name;
	}
	public String getName()
	{
		return name;
	}
	
	//getter & setter for Marks
	public void setMarks(double Marks)
	{
		this.marks=Marks;
	}
	public double getMarks()
	{
		return marks;
	}
	
	//getter & setter for Standard
	public void setStandard(String Standard)
	{
		this.standard=Standard;
	}
	public String getStandard()
	{
		return standard;
	}
	
	//getter & setter for MobileNO
	public void setMobileno(String Mobileno)
	{
		this.mobile_no=Mobileno;
	}
	public String getMobileno()
	{
		return mobile_no;
	}

}

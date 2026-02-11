package com.FileHandling;

import java.io.FileReader;

public class Reader 
{
	static void readfile()
	{
		try
		{
	FileReader fr=new FileReader("C:\\Users\\Vaishnavi\\OneDrive\\Documents\\Java Notes\\Java Notes.pdf");
	
	int data;
	
	while((data=fr.read())!=-1)
	{
		System.out.print((char)data);
	}
	}
		
	catch(Exception e)
	{
		System.out.println(e.getMessage());
	}
	}
	
	public static void main(String args[])
	{
		 Reader.readfile();
	}

}

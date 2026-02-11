package com.Exception;

import java.io.File;

import java.io.FileReader; 

public class Throwse
{
	///Declare The Exception
	///Caller Need To handle The Exception
	static void readfile() throws Exception
	{
		
	FileReader fr=new FileReader("C:\\Users\\Vaishnavi\\OneDrive\\Desktop//Vaishnavi.txt");
	
	int data;
	
	while((data=fr.read())!=-1)
	{
		System.out.print((char)data);
	}
	}
	
	
	public static void main(String args[])
	{
//		readfile();
	}


}

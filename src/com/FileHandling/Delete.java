package com.FileHandling;

import java.io.File;

import java.io.FileReader;

public class Delete
{
	public static void main(String args[])
	{
		File file=new File("C:\\Users\\Vaishnavi\\OneDrive\\Desktop\\Student.txt");
		file.delete();
		
		System.out.println("File Will Be Deleted Sucessfully....");
	}

}

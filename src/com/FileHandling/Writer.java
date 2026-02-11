package com.FileHandling;
import java.io.File;
import java.io.IOException;
import java.io.FileWriter;

public class Writer
{
	public static void main(String args[]) throws IOException
	{
		
	
     FileWriter fw=new FileWriter("C:\\Users\\Vaishnavi\\OneDrive\\Desktop\\FILEHANDLING//omii.java",true);
     int id=3;
     String name="Gayatri";
     String address="Hadpsar";
     
     fw.write("\n===========================");
     
     fw.write("\nID: " +id);
     fw.write("\nName: " +name);
     fw.write("\nAddress: " +address);
//	for(int i=1;i<=10;i++)
//	{
//	int number=(int)	(Math.random()*100000);
//	fw.write("\nRandom Number: " +number);
//	}
	
	
	fw.flush();
	
	System.out.println("File Write...");
	}

}

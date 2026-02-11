package com.FileHandling1;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CRUD
{
	void createfile()
	{
	File file =new File("C:\\Users\\Vaishnavi\\OneDrive\\Desktop\\FILEHANDLING\\Product.txt");
	

	try {
	if(file.createNewFile())
	{
		System.out.println("File Created...");
	}
	else
	{
	System.out.println("File Already Exist....");	
	}
	}catch(Exception e)
	{
		e.getMessage();
	}
	}
	
	void writefile()
	{
		Product product[]=new Product[5];
		
		FileWriter fw=null;
		
		Product p=new Product();
		p.setName("Sugar");
		p.setPrice(40);
		p.setQuantity("1kg");
		
		Product p1=new Product();
		p1.setName("Rice");
		p1.setPrice(90);
		p1.setQuantity("5kg");
		
		Product p2=new Product();
		p2.setName("Poha");
		p2.setPrice(45);
		p2.setQuantity("2kg");
		
		Product p3=new Product();
		p3.setName("Chips");
		p3.setPrice(50);
		p3.setQuantity("10");
		
		Product p4=new Product();
		p4.setName("Chulbule");
		p4.setPrice(100);
		p4.setQuantity("20");
		
		product[0]=p;
		product[1]=p1;
		product[2]=p2;
		product[3]=p3;
		product[4]=p4;
		
		System.out.println("Data Written...");
		
		try {
		 fw=new FileWriter("C:\\Users\\Vaishnavi\\OneDrive\\Desktop\\FILEHANDLING\\Product.txt");
		 
		fw.write("PRODUCT DETAILS");
		for(int i=0;i<product.length;i++)
		{
		fw.write("\n========================");
		fw.write("\nNAME: " +product[i].getName());	
		fw.write("\nPRICE: " +product[i].getPrice());	
		fw.write("\nQUANTITY: " +product[i].getQuantity());	
		}
		
		fw.flush();
		
		}catch(IOException e)
		{
			e.getMessage();
		}
	}
	
	void readfile()
	{
		FileReader fr=null;
		try {
		 fr=new FileReader("C:\\Users\\Vaishnavi\\OneDrive\\Desktop\\FILEHANDLING\\Product.txt");
		int data;
		
		while((data=fr.read())!=-1)
		{
			System.out.print((char)data);
		}
		
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		
		finally
		{
			try {
			fr.close();
			}catch(Exception e)
			{
				e.printStackTrace();
			}
		}
	}
	
	void deletefile()
	{
		File file=new File("C:\\\\Users\\\\Vaishnavi\\\\OneDrive\\\\Desktop\\\\FILEHANDLING\\\\Student.txt");
		if(file.exists())
		{
			file.delete();
			System.out.println("\nFile Deleted....");
		}
		else
		{
			System.out.println("File Already Exists...");
		}
	}
	
	public static void main(String[] args) 
	{
		CRUD crud =new CRUD();
//		crud.createfile();
//		crud.writefile();
		crud.readfile();
//		crud.deletefile();
	}
}

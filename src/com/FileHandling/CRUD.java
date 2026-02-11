package com.FileHandling;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CRUD
{
	void createfile()
	{
		File file=new File("C:\\Users\\Vaishnavi\\OneDrive\\Desktop\\FILEHANDLING\\Student1.txt");
		
		 try
		 {
		if(file.createNewFile())
		{
			System.out.println("File Created");
		}
		else
		{
		System.out.println("File Already Exist");	
		}
		
	     } catch(IOException e)
		 {
			 e.printStackTrace();
		 }
	}
	
	
	void writefile()
	{
//		Student s1=new Student();
//		
//		s1.setId(2);
//		s1.setName("Yashh");
//		s1.setAddress("Pune");
//		s1.setAge(28);
//		
//		Student s2=new Student();
//		s2.setId(2);
//		s2.setName("Ovii");
//		s2.setAddress("MUmbai");
//		s2.setAge(5);
		
		Student s1=new Student();
		s1.setId(1);
		s1.setName("Omakr");
		s1.setAddress("Pune");
		s1.setAge(15);
		
		Student s2=new Student();
		s2.setId(2);
		s2.setName("sahil");
		s2.setAddress("Mumbai");
		s2.setAge(24);
		
		Student s3=new Student();
		s3.setId(3);
		s3.setName("Vaibhav");
		s3.setAddress("kolhapur");
		s3.setAge(34);
		
		Student [] students=new Student[3];
		students[0]=s1;
		students[1]=s2;
		students[2]=s3;
		
		try {
		FileWriter fw=new FileWriter("C:\\\\Users\\\\Vaishnavi\\\\OneDrive\\\\Desktop\\\\FILEHANDLING\\\\Student1.txt");
		
		for(int i=0;i<students.length;i++)
		{
			fw.write("\n--------------------------");
			fw.write("\nID: " +students[i].getId());
		    fw.write("\nName: " +students[i].getName());
			fw.write("\nAddress: "+students[i].getAddress());
			fw.write("\nAge: " +students[i].getAge());
		}
//		for(Student s:students)
//		{
//			System.out.println(s.getId());
//			System.out.println(s.getName());
//			System.out.println(s.getAddress());
//			System.out.println(s.getAge());
//		}
		
		
		
//		fw.write("\nID: " +s2.getId());
//		fw.write("\nName: " +s2.getName());
//		fw.write("\nAddress: " +s2.getAddress());
//		fw.write("\nAge: " +s2.getAge());
//		
//	     fw.write("\nID: " +s1.getId());
//	     fw.write("\nName: " +s1.getName());
//	     fw.write("\nAddress: " +s1.getAddress());
//	     fw.write("\nAge: " +s1.getAge());
	     
		fw.flush();
	     System.out.println("Data Written");
	    }catch(IOException e)
		{
		e.printStackTrace();
		}
	  
	     
	}
	
	void readfile()
	{
		try {
		FileReader fr=new FileReader("C:\\Users\\Vaishnavi\\OneDrive\\Desktop\\FILEHANDLING\\Student1.txt");
		int data;
		
		while((data=fr.read())!=-1)
		{
			System.out.print((char)data);
		}
		
		}catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	void deletefile()
	{
		File file=new File("C:\\\\Users\\\\Vaishnavi\\\\OneDrive\\\\Desktop\\\\FILEHANDLING\\\\Student.txt");
		
		if(file.exists())
		{
			file.delete();
			System.out.println("File Deleted...");
		}
		else
		{
			System.out.println("File Already Exists...");
		}
	}
		 
		public static void main(String args[])
		{
			CRUD crud=new CRUD();
//			crud.createfile();
//			try {
//			crud.writefile();
//			}catch(NullPointerException e)
//			{
//			System.out.println(e.getMessage());
//			}
			crud.readfile();
//			crud.deletefile();
		}
	
	

}

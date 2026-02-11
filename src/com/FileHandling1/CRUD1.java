package com.FileHandling1;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CRUD1
{
	void createfile()
	{
		File file=new File("C:\\Users\\Vaishnavi\\OneDrive\\Desktop\\FILEHANDLING\\Employee.txt");
		
		try {
		if(file.createNewFile())
		{
			System.out.println("file Created...");
		}
		else
		{
			System.out.println("File Already Exist....");
		}
		}catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	
	void writefile()
	{
		
		Employee employee[]=new Employee[4];
		Employee emp=new Employee();
		emp.setId(1);
		emp.setName("Vaishnvi");
		emp.setAddress("Satara");
		emp.setAge(19);
		emp.setSalary(239000);
		
		Employee emp1=new Employee();
		emp1.setId(2);
		emp1.setName("Gayatri");
		emp1.setAddress("Chakan");
		emp1.setAge(20);
		emp1.setSalary(556578);
		
		Employee emp2=new Employee();
		emp2.setId(3);
		emp2.setName("Shweta");
		emp2.setAddress("Latur");
		emp2.setAge(21);
		emp2.setSalary(243532);
		
		Employee emp3=new Employee();
		emp3.setId(4);
		emp3.setName("Asmita");
		emp3.setAddress("Mumbai");
		emp3.setAge(23);
		emp3.setSalary(454757);
		
		employee[0]=emp;
		employee[1]=emp1;
		employee[2]=emp2;
		employee[3]=emp3;
		FileWriter fw=null;
		try {
		 fw=new FileWriter("C:\\Users\\Vaishnavi\\OneDrive\\Desktop\\FILEHANDLING\\Employee.txt");
		
		 System.out.println("File Written...");
		
		for(int i=0;i<employee.length;i++)
		{
		fw.write("\n--------------------------------------");
		
		fw.write("\nID: " +employee[i].getId());
		fw.write("\nNAME: " +employee[i].getName());
		fw.write("\nAddress: " +employee[i].getAddress());
		fw.write("\nAGE: " +employee[i].getAge());
		fw.write("\nSALARY: " +employee[i].getSalary());
		
		}
		}catch(IOException e)
		{
			e.printStackTrace();
		}
		try {
		fw.flush();
		}catch(IOException e)
		{
			e.printStackTrace();
		}			
	}
	
	void readfile()
	{
		try {
		FileReader fr=new FileReader("C:\\Users\\Vaishnavi\\OneDrive\\Desktop\\FILEHANDLING\\Employee.txt");
		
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
		File file=new File("C:\\Users\\Vaishnavi\\OneDrive\\Desktop\\FILEHANDLING\\Student.txt");
		
		if(file.exists())
		{
			file.delete();
			System.out.println("File Deleted...");
		}
		else
		{
			System.out.println("File Already Exist....");
		}
	}
	
	public static void main(String args[])
	{
		CRUD1 crud=new CRUD1();
//		crud.createfile();
//		crud.writefile();
//		crud.readfile();
		crud.deletefile();
	}

}

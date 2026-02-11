package com.FileHandling;

import java.io.File;
import java.io.IOException;

public class Create 
{
public static void main(String args[]) throws IOException
{     //Text File
	File file=new File("C:\\Users\\Vaishnavi\\OneDrive\\Desktop\\FILEHANDLING//aadi.txt");
	
	file.createNewFile();
	
	System.out.println("File Created...");
//	
//	Pdf File
//	File file=new File("C:\\Users\\Vaishnavi\\OneDrive\\Desktop\\FILEHANDLING\\vaishu.pdf");
//	Jpeg File
//     File file=new File("C:\\Users\\Vaishnavi\\OneDrive\\Desktop\\FILEHANDLING\\ovi.jpeg");
//	Png File
//	File file=new File("C:\\Users\\Vaishnavi\\OneDrive\\Desktop\\FILEHANDLING\\apple.png");
//	Img File
//	File file=new File("C:\\Users\\Vaishnavi\\OneDrive\\Desktop\\FILEHANDLING\\advik.img");
//	c File
//	File file=new File("C:\\Users\\Vaishnavi\\OneDrive\\Desktop\\FILEHANDLING\\mudra.c");
//	Cpp File
//	File file=new File("C:\\Users\\Vaishnavi\\OneDrive\\Desktop\\FILEHANDLING\\ishuu.cpp");
//	Java File
//	File file=new File("C:\\Users\\Vaishnavi\\OneDrive\\Desktop\\FILEHANDLING\\omii.java");
//	//Python File
////	File file=new File("C:\\Users\\Vaishnavi\\OneDrive\\Desktop\\FILEHANDLING\\smita.py");
//	
//	for(int i=1;i<=100;i++)
//	{
//	File file=new File("C:\\Users\\Vaishnavi\\OneDrive\\Desktop\\File\\file'"+i+"'.txt");
//	file.createNewFile();
//	System.out.println("File Created...");
//	}
	
}

}

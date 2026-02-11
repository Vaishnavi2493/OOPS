package com.FileHandling;

public class Test 
{
	public static void main(String[] args) 
	{
		Student s1=new Student();
		s1.setId(1);
		s1.setName("Sahil");
		s1.setAddress("Satara");
		s1.setAge(24);
		
	    Student s2=new Student();
	    s2.setId(2);
	    s2.setName("Omkar");
	    s2.setAddress("Pune");
	    s2.setAge(23);
	    
	    Student s3=new Student();
	    s3.setId(3);
	    s3.setName("Vaibhav");
	    s3.setAddress("Mumbai");
	    s3.setAge(26);
	    
	    Student students[]=new Student[3];
	    students[0]=s1;
	    students[1]=s2;
	    students[2]=s3;
	    
//	    for(int i=0;i<students.length;i++)
//	    {
//	    	System.out.println(students[i].getId());
//	    	System.out.println(students[i].getName());
//	    	System.out.println(students[i].getAddress());
//	    	System.out.println(students[i].getAge());
//	    }
	    
	    for(Student s:students)
	    {
	    	System.out.println(s.getId());
	    	System.out.println(s.getName());
	    	System.out.println(s.getAddress());
	    	System.out.println(s.getAge());
	    	
	    	System.out.println("----------------------------");
	    }
	    
	}
	
	
    

}

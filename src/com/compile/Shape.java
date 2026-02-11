package com.compile;

public class Shape
{


		void area(int a,int b)
		{
		System.out.println("Area Of Rectangle: " +(a*b))	;
		}
		
		void area(double side1, double side)
		{
		System.out.println("Area Of Square: " +(side1*side));	
		}
		
		public static void main(String args[])
		{
			Shape s1=new Shape();
			s1.area(8, 9);
			s1.area(4, 4);
		

	}
		

}




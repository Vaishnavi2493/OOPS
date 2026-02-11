package Interface1;

public class Rectangle implements Shape
{
	int length,breadth;
	Rectangle(int length,int breadth)
	{
	this.length=length;
	this.breadth=breadth;
	}
public void CalculateArea()
{
	System.out.println("Area Of Rectangle: " +(length*breadth));
}
}

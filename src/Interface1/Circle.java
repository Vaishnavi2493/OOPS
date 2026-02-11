package Interface1;

public class Circle implements Shape
{
	double radius;
	
	Circle(double radius)
	{
		this.radius=radius;
	}
public void CalculateArea()
{
	System.out.println("Area Of Circle: " +(3.14*radius*radius));
}
}

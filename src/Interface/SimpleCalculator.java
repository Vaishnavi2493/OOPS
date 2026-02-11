package Interface;

public class SimpleCalculator implements Calculator
{
@Override
public int add(int a,int b)
{
return a+b;	
}

public double sub(double a,double b)
{
	return a-b;
}
}

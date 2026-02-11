package Interface;

public class Main
{
public static void main(String[] args) 
{
    Calculator c=new SimpleCalculator();
	
	System.out.println("Addition Of Two Numbers: " +c.add(676, 6576));
	
	System.out.println("Substraction Of Two Numbers: " +c.sub(67.674, 0.78));
}
}

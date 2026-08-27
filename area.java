//A Program to calculate the area of a rectangular ground
import java.util.Scanner;
public class area 
{
	public static void main(String args[])
	{
		double area, length, breadth;
		Scanner sc= new Scanner(System.in);
		System.out.print("Enter Length: ");
		length=sc.nextDouble();
		System.out.print("\nEnter Breadth: ");
		breadth= sc.nextDouble();
		area= length*breadth;
        	System.out.println("\nArea: " + area);
	}
}
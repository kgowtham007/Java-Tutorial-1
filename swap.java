//A Program to swap two numbers with and without third variable
import java.util.Scanner;
public class swap 
{
	int num1, num2;
	Scanner sc= new Scanner(System.in);
	void input()
	{
		System.out.print("Enter 1st number: ");
		num1=sc.nextInt();
		System.out.print("\nEnter 2nd Number: ");
		num2= sc.nextInt();
	}
	void withVariable(int a, int b)
	{
		int temp= a;
		a= b;
		b= temp;
		System.out.println("\nSwapped with Temp Variable: ");
		System.out.println("Num1: " + a + "\nNum2: "+ b);
	}
	void withoutVariable(int a, int b)
	{
		
		System.out.println("\nSwapped without Temp Variable: ");
		System.out.println("Num1: " + b + "\nNum2: "+ a);
	}
		
	public static void main()
	{
		swap s1 = new swap();
		s1.input();
		s1.withVariable(s1.num1, s1.num2);
		s1.withoutVariable(s1.num1, s1.num2);
	}
}
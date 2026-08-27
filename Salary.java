//A program to calculate total salary
import java.util.Scanner;
public class Salary
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Basic salary: ");
		double bs= sc.nextDouble();
		System.out.print("\nEnter Allowance: ");
		double ac= sc.nextDouble();
		double total_sal = bs + ac;
		System.out.println("\nBasic salary =" + bs);
		System.out.println("Allowance =" + ac);
		System.out.println("Total Salary = " + total_sal);
	}
}
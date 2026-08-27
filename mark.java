//A Program to find weather the student in pass or fail
import java.util.Scanner;
public class mark 
{
	double mark;
	Scanner sc = new Scanner (System.in);
	void input()
	{
		System.out.print("Enter the mark: ");
		mark= sc.nextInt();
	}
   	void display()
    	{
        	if(mark >=50) System.out.println("PASS");
		else System.out.println("FAIL");
	}	
	public static void main()
	{
		mark m1 = new mark();
		m1.input();
		m1.display();
	}
}
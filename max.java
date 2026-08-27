//A Program to calculate the maximum of three
import java.io.*;
public class max 
{
	int num1, num2, num3; 
	InputStreamReader isr = new InputStreamReader(System.in);
	BufferedReader br = new BufferedReader(isr);
	void input() throws IOException
	{
		System.out.print("Enter Num1: ");
		num1= Integer.parseInt(br.readLine());
		System.out.print("Enter Num2: ");
		num2= Integer.parseInt(br.readLine());
		System.out.print("Enter Num3: ");
		num3= Integer.parseInt(br.readLine());
	}	
    	void display()
    	{
        	System.out.println("\nHighest: " + Math.max(num1, 			                                 (Math.max(num2, num3))));
	}	
	public static void main(String args[])throws IOException
	{
		max m1 = new max();
		m1.input();
		m1.display();
	}
}


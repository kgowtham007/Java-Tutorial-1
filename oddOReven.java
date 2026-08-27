//A Program to calculate odd or even seat number
import java.io.*;
public class oddOReven 
{
	int seat_no;
	InputStreamReader isr = new InputStreamReader(System.in);
	BufferedReader br = new BufferedReader(isr);
	void input() throws IOException
	{
		System.out.print("Enter Seat Number: ");
		seat_no=Integer.parseInt(br.readLine());
	}
    	void display()
    	{
		if((seat_no)%2==0) System.out.println("\nEven");
		else System.out.println("\nOdd");
	}	
	public static void main() throws IOException
	{
		oddOReven o1 = new oddOReven();
		o1.input();
		o1.display();
	}
}
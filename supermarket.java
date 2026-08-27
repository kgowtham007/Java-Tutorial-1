//A Program to compare two products arithmetically
public class supermarket 
{
	double total, difference, product, quotient, remainder, product1, 	product2;
    	void display()
    	{
        	System.out.println("Total    : " + (product1 + product2));
        	System.out.println("Difference: " + (product1 - product2));
        	System.out.println("Product : " + (product1 * product2));
        	System.out.println("Quotient : " + (product1 / product2));
		System.out.println("Remainder : " + (product1 % product2));	}	
	public static void main()
	{
		supermarket s1 = new supermarket();
		s1.product1= 50;
		s1.product2= 20;
		s1.display();
	}
}
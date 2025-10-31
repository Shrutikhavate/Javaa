
package day3;
import java.util.*;
public class ShoppingCart 
{
	public static void main(String[]args)
	{
		String item_nm;
		int item_quantity;
		double item_price;
		double item_total;
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("What item you would like to buy?");
		item_nm=sc.nextLine();
		System.out.print("What is price for each?");
		item_price=sc.nextDouble();
		System.out.print("What quantity you will like to buy?");
		item_quantity=sc.nextInt();
		
		item_total=item_price*item_quantity;
		
		System.out.println("\n~~~~~~~~~~~~~~~~~~~~~Invoice~~~~~~~~~~~~~~~~~~~~~~~");
		System.out.println("You have bought "+item_quantity+" "+item_nm+"/s");
		System.out.println("Your total is Rs."+item_total);
		
		sc.close();
		
	}

}

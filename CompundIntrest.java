package day3;
import java.util.*;
public class CompundIntrest 
{
	public static void main(String[]args)
	{
		double amount,rate,principle;
		int year;
		
		Scanner sc=new Scanner(System.in);
		System.out.println("~~~ENTER DETAILS~~~");
		
		System.out.print("Enter Principle:");
		principle=sc.nextDouble();
		
		System.out.print("Enter Rate:");
		rate=sc.nextDouble();
		
		System.out.print("Enter Years:");
		year=sc.nextInt();
		
		amount=principle*Math.pow((1+(rate/100)),year);
		
		System.out.println("~~~~~~~~~~~~~~CI CALCULATOR~~~~~~~~~~~~~~~~~~");
		System.out.printf("Amount: %.2f",amount);
		
		System.out.printf("\nCompound Intrest :%.2f",(amount-principle));
		
	}

}

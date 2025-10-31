package day3;
import java.util.Random;
import java.util.*;
public class Coin 
{
	public static void main(String[]args)
	{
	Random r=new Random();
	Scanner sc=new Scanner(System.in);
	boolean isHead;
	String choice;
	
	do
	{
		isHead = r.nextBoolean(); 
		if(isHead)
		{
			System.out.println("HEADS");
		}
		else
		{
			System.out.println("TAILS");
		}
		System.out.print("Do you want to flip again? (yes/no): ");
		choice = sc.nextLine();
	}while(choice.equalsIgnoreCase("yes"));
	}
}


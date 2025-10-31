package day3;
import java.util.*;
public class WeightConverter 
{
	public static void main(String[]args)
	{
		double weight,kgs,lbs;
		int opt;
		Scanner sc=new Scanner(System.in);
		System.out.println("⚖️ ⚖️ ⚖️ ⚖️ ⚖️ ⚖️ Welcome To Weight Converter ⚖️ ⚖️ ⚖️ ⚖️ ⚖️ ⚖️ \n");
		System.out.println("1.Convert Kilograms into Pounds ");
		System.out.println("2.Convert Pounds into Kilogram \n");
		System.out.print("Choose a option:");
		opt=sc.nextInt();

		switch(opt)
		{
		case 1:
			System.out.print("\nEnter weight in kgs:");
			kgs=sc.nextDouble();
			lbs=kgs*2.2046;
			System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
			System.out.printf("Weight in pounds: %.2f lbs", lbs );
			break;
		case 2:
			System.out.print("Enter weight in pounds:");
			lbs=sc.nextDouble();
			kgs=lbs/2.2046;
			System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
			System.out.printf("Weight in Kilograms: %.2f kg",kgs);
			break;
		default:
			System.out.println("Choose option 1 or 2");
		}
		sc.close();
	}

}

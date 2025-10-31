package day3;
import java.util.*;
public class NumberGuessing 
{
	public static void main(String[]args)
	{
		int guess;
		Random r=new Random();
		int n;
		int attempts=0;
		String choice;
		Scanner sc=new Scanner(System.in);
		n=r.nextInt(1,50);
		do
		{
			System.out.print("🎯 Enter you guess:");
			guess=sc.nextInt();
			sc.nextLine();
			attempts++;
			if(guess>n)
			{
				if(guess-n<=10)
				{
					System.out.println("❌ You are Close!!! Try again 😉");
				}
				else
				{
					System.out.println("❌ TOO HIGH! Try again 😊");
				}
			}
			else if(guess<n)
			{
				if(n-guess<=10)
				{
					System.out.println("❌ You are Close!!! Try again 😉");
				}
				else
				{
					System.out.println("❌ TOO LOW!! Try again 😊");
				}
			}
			else
			{
				System.out.println("You Won!! 🥳🍾🥂🎉🎊🎇");
			}
			if(attempts>=5)
			{
				System.out.println("YOU LOST!!! BETTER LUCK NEXT TIME 🫂🫂🫂");
				System.out.println("The number was :"+n);
				break;
			}
			
		}while(guess!=n);
		
	}
}

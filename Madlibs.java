package day3;
import java.util.*;
public class Madlibs 
{
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		
		String adjective1;
		String noun;
		String verb;
		String adjective2;
		String adjective3;
		String adjective4;
		
		
		System.out.print("Enter adjective1::");
		adjective1=sc.nextLine();
		System.out.print("Enter noun(animal|person)::");
		noun=sc.nextLine();
		System.out.print("Enter verb(ending with ing)::");
		verb=sc.nextLine();
		System.out.print("Enter adjective2::");
		adjective2=sc.nextLine();
		System.out.print("Enter adjective3::");
		adjective3=sc.nextLine();
		System.out.print("Enter adjective4::");
		adjective4=sc.nextLine();
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
		System.out.println("Today I went to an "+ adjective1  + " zoo.");
		System.out.println("In an exhibit, I saw a "+noun+".");
		System.out.println(noun+ " was "+ adjective2 +" and "+ adjective3 + " ! ");
		System.out.println("I was "+adjective4+" !");
		
	}

}

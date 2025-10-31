package day3;
import java.util.*;

public class Hypothenus 
{
	public static void main(String[]args)
	{
		int a,b;
		double hypo;
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter a side of Triangle:");
		a=sc.nextInt();
		
		System.out.print("Enter another side of Triangle:");
		b=sc.nextInt();
		
		
		hypo=Math.sqrt(Math.pow(a, 2)+Math.pow(b, 2));
	
		System.out.printf("Hypotenuse: %.2f", hypo);

		sc.close();
	}


}

package day4;
import java.util.*;
public class Search {

	public static void main(String[] args)
	{
		int[]a= {3,6,1,8,9};
		int n;
		boolean isFound=false;
		Scanner sc=new Scanner(System.in);
		do
		{
		isFound=false;
		System.out.println("Enter value you wanna search:");
		n=sc.nextInt();
		
		for(int i=0;i<=a.length-1;i++)
		{
			if(n==a[i])
			{
				System.out.println("Element "+n+" found at location:"+i);
				isFound=true;
				break; 
			}
		}
		if(isFound==false&&n!=0)
		{
			System.out.println("Element not found..!");
		}
		}while(n!=0);
		
	}
}

package day4;
import java.util.*;
public class Varargs 
{
	public static void main(String[]args)
	{
		int a=add(4,5);
		System.out.println("Sum:"+a);
	}
	static int add(int...numbers)
	{
		int tot=0;
		for(int i=0;i<numbers.length;i++)
		{
			tot+=numbers[i];
		}
		return tot;
	}
}

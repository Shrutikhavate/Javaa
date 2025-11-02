package day4;
import java.util.*;  
public class Dice 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		Random r=new Random();
		int num_of_dice=0;  
		int roll;
		int tot=0;
		System.out.print("Enter number of dice:");
		num_of_dice=sc.nextInt();
		if(num_of_dice>0)
		{
			System.out.println("You rolled "+num_of_dice+" number of dices.");
			System.out.println("------------------------------------");
			for(int i=1;i<=num_of_dice;i++)
			{
				roll=r.nextInt(1,7);
				System.out.println("You rolled: "+roll+" ! ");
				printDice(roll);
				tot+=roll;
			}
			System.out.println("------------------------------------");
			System.out.println("🎲 Total of all dice: " + tot);
		}
		else
		{
			System.out.println("There should be at least one die");
		}
		sc.close();
	}
		static void printDice(int roll)
		{
			String str1="""
					   -------
					  |       |
					  |   ●   |
					  |       |
					   -------
					""";
			String str2="""
					   -------
					  |       |
					  | ●   ● |
					  |       |
					   -------
					""";
			String str3="""
					   -------
					  | ●     |
					  |   ●   |
					  |     ● |
					   -------
					""";
			String str4="""
					   -------
					  | ●   ● |
					  |       |
					  | ●   ● |
					   -------
					""";
			String str5="""
					   -------
					  | ●   ● |
					  |   ●   |
					  | ●   ● |
					   -------
					""";
			String str6="""
					   -------
					  | ●   ● |
					  | ●   ● |
					  | ●   ● |
					   -------
					""";
			switch(roll)
			{
			case 1:
				System.out.println(str1);
				break;
			case 2:
				System.out.println(str2);
				break;
			case 3:
				System.out.println(str3);
				break;
			case 4:
				System.out.println(str4);
				break;
			case 5:
				System.out.println(str5);
				break;
			case 6:
				System.out.println(str6);
				break;
			default:
				break;
		  }
		}	
}


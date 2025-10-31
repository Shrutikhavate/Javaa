package day3;
import java.util.*;
public class Banking 
{
	 static String name;
	 static int account_number;
	 static int balance = 0;
	 static void createAccount(Scanner sc)
	{
		System.out.print("Enter your name:");
		name=sc.nextLine();
		
		Random r=new Random();
		account_number=r.nextInt(1200,1300);

		System.out.println("🏦 Welcome to XYZ Bank !🏦");
		System.out.println("\nHello "+ name + " your account has been created successfully..!✅");
		System.out.println("Your Account Number is :"+account_number);
		
	}
	static void deposit(Scanner sc)
	{
		int deposit_amount;
		if (name == null) 
		{
		    System.out.println("⚠️ Please create an account first!");
		    return;
		}
		System.out.print("Enter amount you want to deposit:");
		deposit_amount=sc.nextInt();
		System.out.println("💰 Initial Balance="+balance);
		balance+=deposit_amount;
		System.out.println("✅ Deposited Amount:"+deposit_amount);
		System.out.println("💰 Balance after depositing="+balance);
		
	}
	static void withdraw(Scanner sc)
	{
		int withdraw_amount;
		if (name == null) 
		{
		    System.out.println("⚠️ Please create an account first!");
		    return;
		}
		System.out.print("Enter amount you want to withdraw:");
		withdraw_amount=sc.nextInt();
		if(balance>withdraw_amount)
		{
			balance-=withdraw_amount;
			System.out.println("💰 Initial Balance="+balance);
			System.out.println("✅ Withdrawed Amount:"+withdraw_amount);
			System.out.println("💰 Balance after withdrawing="+balance);
		}
		else
		{
			System.out.println("⚠️⚠️⚠️Cannot withdraw due to Insufficient Balance⚠️⚠️⚠️");
		}
	}
	static void showDetails()
	{
		System.out.println("-------------👤Your Details-------------");
		System.out.println("Name: " + name + " | Account Number: " + account_number + " | Balance: " + balance);
	}
	public static void main(String[]args)
	{
		int opt = 0;
		Scanner sc=new Scanner(System.in);
		System.out.println("1.Create Account 🧾");
		System.out.println("2.Deposit 💵");
		System.out.println("3.Withdraw 💸");
		System.out.println("4.Show Details 📄");
		System.out.println("5.Exit 📤");
		do
		{
		System.out.println("--------------------------------------------------------------");
		
		System.out.print("Enter the choice:");
		opt=sc.nextInt();
		sc.nextLine();
	
		
		switch(opt)
		{
		case 1:
			createAccount(sc);
			break;
		case 2:
			deposit(sc);
			break;
		case 3:
			withdraw(sc);
			break;
		case 4:
			showDetails();
			break;
		case 5:
			System.out.println(" Have a nice Day ! 😊");
			break;
		default:
			System.out.println("❎Invalid Choice");
		}
		}while(opt!=5);
		sc.close();
	}

}

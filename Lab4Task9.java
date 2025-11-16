import java.util.Scanner;
public class Lab4Task9 {
	public static void main(String [] args){
		Scanner input = new Scanner(System.in);
		final int pennyValue = 1;
		final int nickelValue = 5;
		final int dimeValue = 10;
		final int quaterValue = 25;
		final int dollarValue = 100;

		System.out.print("Number of pennies : ");
		int pennies = input.nextInt();
		System.out.print("Number of nickels : ");
		int nickels = input.nextInt();
		System.out.print("Number of dimes : ");
		int dimes = input.nextInt();
		System.out.print("Number of quaters : ");
		int quaters = input.nextInt();

		int total = (pennies * pennyValue) + (nickels * nickelValue) + (dimes * dimeValue) + (quaters * quaterValue);
		if(total == dollarValue){
		System.out.println("The sum is equal to 1 dollar");
		System.out.println("Congradulations you won the game");
		}
		else if(total > dollarValue){
		System.out.println("The sum is greater than 1 dollar");
		System.out.println("You lost the game");1
		}
		else if(total < dollarValue){
		System.out.println("The sum is less than 1 dollar");
		System.out.println("You lost the game");
		}
		
		}
	}
		


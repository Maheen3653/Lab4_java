import java.util.Scanner;
	public class Lab4Task5 {
	public static void main(String [] args){
	Scanner input = new Scanner(System.in);
		System.out.print("Enter num1: ");
		int num1 = input.nextInt();

		System.out.print("Enter num2: ");
		int num2 = input.nextInt();

		System.out.print("Enter num3: ");
		int num3 = input.nextInt();
		
		
		if(num1 == num2 && num2 == num3){
		System.out.print(3);
		}
		else if(num1 == num2 || num2 == num3 || num3 == num1){
		System.out.print(2);
		}
		else{ 
		System.out.print(0);
		}
		}
	}


		
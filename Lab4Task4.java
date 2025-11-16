import java.util.Scanner;
public class Lab4Task4 {
	public static void main(String [] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter first num: ");
		int a = input.nextInt();
		System.out.print("Enter second num: ");
		int b = input.nextInt();
		
		if (a < b){
		System.out.print("Minimum: " + a);
		}
		else {
		System.out.print("Minimum: " + b);
		
		}
		}
	}
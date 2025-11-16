import java.util.Scanner;
public class Lab4Task6 {
	public static void main(String [] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter a number between 1 to 10: ");
		int number = input.nextInt();
		
		switch(number){
		case 1:
		System.out.print("i");
		break;

		case 2:
		System.out.print("ii");
		break;

		case 3:
		System.out.print("iii");
		break;

		case 4:
		System.out.print("iv");
		break;

		case 5:
		System.out.print("v");
		break;

		case 6:
		System.out.print("vi");
		break;

		case 7:
		System.out.print("vii");
		break;

		case 8:
		System.out.print("viii");
		break;

		case 9:
		System.out.print("ix");
		break;

		case 10:
		System.out.print("x");
		break;
		
		default:
		System.out.print("Number is not in the range");
		}
		}
	}



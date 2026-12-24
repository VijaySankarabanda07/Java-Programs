//1. Take an integer (1 to 7) and print the corresponding day name
//(e.g., 1 -> Monday). Handle invalid numbers in the default block.

package programs;

import java.util.Scanner;

public class SwitchCase2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String Choice;
		
		
		
		do {
			System.out.println(" Enter number");
			int Num = sc.nextInt();
		switch (Num) {

		case 1 -> System.out.println(" Monday");
		case 2 -> System.out.println(" Tuesday");
		case 3 -> System.out.println(" wednesday");
		case 4 -> System.out.println(" thursday");
		case 5 -> System.out.println(" friday");
		case 6 -> System.out.println(" saturday");
		case 7 -> System.out.println(" sunday");

		
default ->System.out.println(" Invalid Number");
	}
		System.out.println(" if you continue this one y for yes /n for no");
		Choice=sc.next();
} while(Choice.equalsIgnoreCase("y"));
		System.out.println(" program ended");
}
}
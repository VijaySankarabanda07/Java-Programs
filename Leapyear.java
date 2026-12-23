
//Check if a given year is a leap year using nested conditions:
//• Divisible by 4 -> Check if divisible by 100 -> If yes, must also be divisible by 400.

package programs;

import java.util.Scanner;

public class Leapyear {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		System.out.println(" Enter year:");
		int Year = sc.nextInt();
		if (Year % 400 == 0) {
			System.out.println("  Leap year ");

		} else if (Year % 100 == 0) {
			System.out.println("This year not a Leap year ");
		} else if (Year % 4 == 0) {
			System.out.println(" Leap Year");
		}else {
			System.out.println("Not a Leap Year");
		}

		sc.close();
	}

}

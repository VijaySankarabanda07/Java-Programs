// Given an integer, print "Even" if it is divisible by 2 else print "odd"

package programs;

import java.util.Scanner;

public class TestLS3 {

	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number");
		int b = sc.nextInt();
		if (b % 2 == 0) {
			System.out.println(" B is Even number");
		} else {
			System.out.println(" B is  Odd number");
		}
		sc.close();
	}

}

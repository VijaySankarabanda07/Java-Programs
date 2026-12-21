package programs;

import java.util.Scanner;

public class TestLS4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter Number");
		int x =sc.nextInt();
		x=30;
		if(x>15) {
			System.out.println("A");
			if (x>20)
			System.out.println("B");
			else
				System.out.println("c");
		}
		System.out.println("D");
sc.close();
	}

}

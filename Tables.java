package programs;

import java.util.Scanner;

public class Tables {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println(" Enter a Number");
		int v=sc.nextInt();
		for(int i=1;i<=10;i++) {
			
			System.out.println(v+"X"+i+"="+(v*i));
		}
	}

}

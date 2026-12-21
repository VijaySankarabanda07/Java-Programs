//1. Take an integer input and print "Positive" if the number is greater than zero. 
//if the number is less than zero print "negative".

package programs;

import java.util.Scanner;

public class TestLS {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");
		int a = sc.nextInt();
		
if(a>0){
	System.out.println("positive");
}
else{
	System.out.println("negative");
}
	}

}

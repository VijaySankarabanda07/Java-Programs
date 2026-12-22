//Take a person's age as input. 
//Print if they are eligible to vote (18+). 
//If they are 60 or older, also print that they qualify for senior citizen benefits.

package programs;

import java.util.Scanner;

public class Senior {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
System.out.println("Enter your age ");
int age =sc.nextInt();

    if (age >= 18) {
        System.out.println("Eligible for voting");
        if (age >= 60) {
            System.out.println("Qualifies for senior citizen benefits");
    } else {
        System.out.println("Not eligible for voting");
    }

   
    }
	
	}
}


	



package programs;

import java.util.Scanner;

public class SwitchCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int Choice;
		
		do {
		System.out.println(" Enter Jersey Number");
		 int Jersey=sc.nextInt();
		 
			switch(Jersey) {
			case 17-> {
				System.out.println(" Jersey Number 17");
				System.out.println(" AB devillers");
			
			}
			case 22 ->{
				System.out.println(" Jersey Number 22");
				System.out.println(" Kane Williams");
			}
			case 31 ->{
				System.out.println("Jersey Number 31");
				System.out.println(" Warner");
				
			}
			case 8 ->{
				System.out.println("Jersey Number 8");
				System.out.println(" Tim David ");
			}
			default ->
				System.out.println(" This Jersey Number player was not playing Today ");
			
			}
			System.out.println(" do you want continue this one /yes=1 or No=2");
			Choice=sc.nextInt();
		} while(Choice ==1) ;
		System.out.println(" program ended");
			
		
		
		 
		
	}

}

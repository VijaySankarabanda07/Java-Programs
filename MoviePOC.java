package programs;

import java.util.Scanner;

public class MoviePOC {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("..................................");
		System.out.println("       Welcome to VJ theater");
		System.out.println("..................................");
		String Name;
		int Age;
		int Choice;
		int Ticket;
		double Amount;
		double TicketPrice;
		double TotalAmount;
		System.out.println("Enter Customer Name:  ");
		Name = sc.nextLine();
		System.out.println(" Enter your Age;");
		 System.out.println(" \n choice movies");
		System.out.println(" 1. Action movie Rs:"+200);
		System.out.println(" 2. Romantic movie Rs:"+150);
		System.out.println(" 3. horror movie Rs:"+100);
		
	}
}

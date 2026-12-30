
package programs;

import java.util.Scanner;

public class MoviePOC {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String Name;
        int Age;
        int Choice = 0;
        int Ticket;
        double Amount;
        double TicketPrice = 0;
        double TotalAmount;

        System.out.println("..................................");
        System.out.println("       Welcome to VJ Theater");
        System.out.println("..................................");

        System.out.print("Enter Customer Name: ");
        Name = sc.nextLine();

        System.out.print("Enter your Age: ");
        Age = sc.nextInt();

        System.out.println("\nChoose Movies:");
        System.out.println("1. Action Movie   Rs.200");
        System.out.println("2. Romantic Movie Rs.150");
        System.out.println("3. Horror Movie   Rs.100");

        System.out.print("Select your movie: ");
        Choice = sc.nextInt();

        if (Choice == 1) {
            TicketPrice = 200;
            System.out.println("Selected Movie: Action Movie");
        }
        else if (Choice == 2) {
            TicketPrice = 150;
            System.out.println("Selected Movie: Romantic Movie");
        }
        else if (Choice == 3) {
            TicketPrice = 100;
            System.out.println("Selected Movie: Horror Movie");
        }
        else {
            System.out.println("Invalid Movie Selection!");
        }

        if (Choice >= 1 && Choice <= 3) {

            if (Age >= 18) {

                System.out.println("Age Verification: Successful");

                System.out.print("Enter Number of Tickets: ");
                Ticket = sc.nextInt();

                if (Ticket > 0) {

                    TotalAmount = TicketPrice * Ticket;

                    System.out.println("Total Amount: Rs." + TotalAmount);

                    System.out.print("Enter Available Amount: ");
                    Amount = sc.nextDouble();

                    if (Amount >= TotalAmount) {

                        System.out.println("\n===== BOOKING DETAILS =====");
                        System.out.println("Customer Name: " + Name);
                        System.out.println("Customer Age: " + Age);
                        System.out.println("Number of Tickets: " + Ticket);
                        System.out.println("Total Amount: Rs." + TotalAmount);
                        System.out.println("Payment: Successful");
                        System.out.println("Booking Status: Confirmed");
                        System.out.println("Enjoy Your Movie!");

                    }
                    else {
                        System.out.println("Insufficient Amount!");
                        System.out.println("Booking Failed!");
                    }

                }
                else {
                    System.out.println("Invalid Ticket Quantity!");
                }

            }
            else {
                System.out.println("Age Verification Failed!");
                System.out.println("Not Eligible for this demo booking.");
            }
        }

        sc.close();
    }
}

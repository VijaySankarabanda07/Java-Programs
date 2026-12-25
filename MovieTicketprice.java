package programs;

import java.util.Scanner;

public class MovieTicketprice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
  int choice;
  int Moviechoice,ThreaterChoice,seatChoice;
  int Ticketprice=0,quantity;
   String Movie="";
   String Threater;
   String seattype="";
   int Choice=0;
   do {
	   System.out.println(" =======================");
	   System.out.println("     MOVIE TICKET BOOKING");
	   System.out.println("=========================");
	    // MOVIE SELECTION 
	   
	   System.out.println(" 1.GABBER SINGH");
	   System.out.println(" 2.KUSHI");
	   System.out.println(" 3.THAMMUDU");
	   
	  
	   Moviechoice=sc.nextInt();
	   switch(Moviechoice) {
	   case 1 ->
		   Movie="GABBER SINGH";
		   
		   
	   
	   case 2 ->
		   Movie ="KUSHI";
		   
		   
	   
	   case 3 ->
	   Movie ="THAMMUDU";
		 
		   
	   
	   default ->{
		   System.out.println("Invalid Movie Selection ");
		   continue;
	   }
   }
	   System.out.println("===========================");
	   System.out.println(" Select Threater ");
	   System.out.println("===========================");
	   // SELECT THREATER
	   
	   System.out.println(" 1.AMB threater");
	   System.out.println(" 2.AA threater");
	  
	   ThreaterChoice=sc.nextInt();
	   switch(ThreaterChoice) {
	   case 1 ->
	   Threater="AMB threater";
	   case 2 ->
	   Threater="AA threater";
	   default ->{
		   System.out.println(" Invalid Threater Selection");
		   continue;
	   }
	   }
	   System.out.println(" =======================");
	   System.out.println(" Select Seat Type");
	   System.out.println("========================");
	   // SELECT SEAT TYPE
	  
	   System.out.println("\n1.silver -Rs.250 ");
	   System.out.println("2. Gold - Rs.350");
	   System.out.println("3. premium -Rs.450");
	   seatChoice=sc.nextInt();
	   switch(seatChoice) {
	   case 1 ->{
	   seattype="silver";
	   Ticketprice=250;
	   
	   }
	   case 2 ->{
		   seattype="Gold";
		   Ticketprice=350;
		   
	   }
	   case 3 ->{
		   seattype=" premium ";
		   Ticketprice=450;
		  }
	   default ->{
		   System.out.println(" Invalid Seat Selection");
		   
	   }
	  
	   
		   
	   }
	   System.out.println(" \n Enter Number of Ticket");
	   quantity=sc.nextInt();
	   // Quantity of Ticket
	   if (quantity <=0){
		   System.out.println(" Invalid Ticket Quantity");
		   continue;
		   
	   }
	   //Bill Calculations
	   int Totalamount=Ticketprice* quantity;
	    double gst= Totalamount * 0.05;
	    double finalAmount=Totalamount + gst;
	    System.out.println("\n================================");
        System.out.println("       BOOKING SUMMARY");
        System.out.println("================================");
        
        System.out.println(" Movie         :"+ Movie);
        System.out.println(" Threater        :"+ Threater);
        System.out.println(" seat         :"+ seattype);
        System.out.println(" Ticketprice        : Rs."+ Ticketprice);
        System.out.println("Quantity      : " + quantity);
        System.out.println("Total Amount  : Rs." + Totalamount);
        System.out.println("GST (5%)      : Rs." + gst);
        
        
        
        System.out.println("--------------------------------");
        System.out.println("Final Amount  : Rs." + finalAmount);
        System.out.println("Booking Successful!");
        System.out.println("================================");

        
	   }  while (Choice == 1);

   System.out.println("\nThank you for using Movie Ticket Booking!");

   sc.close();
	   
	}

}

//1. Calculate the total electricity bill based on units consumed:
//      • First 50 units: ₹0.50/unit
//      • Next 100 units (51–150): ₹0.75/unit
//      • Next 100 units (151–250): ₹1.20/unit
//      • Above 250 units: ₹1.50/unit

package programs;

import java.util.Scanner;

public class ElectricBill {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		double Bill = 0;
		System.out.println("_________________________________");

		System.out.println("           ElectricBill");
		System.out.println("_________________________________");
		System.out.println("Enter units");

		int units = sc.nextInt();
		if (units <= 50) {
			Bill = 0.50;
			System.out.println(" consumer consumed less 50 units cost will be Rs:0.50");

			System.out.println("consumer bill:" + Bill * units);
		} else if (units >= 51 && units <= 150) {
			Bill = 0.75;
			System.out.println("consumer consumed 51 to 150 units cost will  be RS: 0.75");
			System.out.println("consumer bill:" + Bill * units);
		} else if (units >= 151 && units <= 250) {
			Bill = 1.20;
			System.out.println("consumer consumed 151 to 250 units cost will  be  Rs:1.20");
			System.out.println("consumer bill:" + Bill * units);

		} else {
			Bill = 1.50;
			System.out.println(" consumer consumed 250 unit above cost will be Rs:1.50 ");
			System.out.println("consumer bill:" + Bill * units);

		}

		sc.close();
	}
}
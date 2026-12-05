import java.util.Scanner; 

public class GroceryBillCalculator {

	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);
		
		//Prompt user for coupon amount as a decimal
		System.out.println("Enter coupon amount as a decimal: ");
		double couponAmount = scnr.nextDouble();
		
		if (couponAmount <= 0 || couponAmount > 1.00) {
			couponAmount = 0.10;
			System.out.println("Invalid coupon amount, default coupon: 10%");
		}
		
		//Prompt user for weekly grocery bills and assign variables week1 - week4
		System.out.println("Enter week 1 grocery bill: ");
		double week1 = scnr.nextDouble();
		
		System.out.println("Enter week 2 grocery bill: ");
		double week2 = scnr.nextDouble();
		
		System.out.println("Enter week 3 grocery bill: ");
		double week3 = scnr.nextDouble();
		
		System.out.println("Enter week 4 grocery bill: ");
		double week4 = scnr.nextDouble();
		
		//Calculate monthly total and weekly average without coupon discount
		double monthlyTotalWithoutCoupon = week1 + week2 + week3 + week4;
		double weeklyAvgWithoutCoupon = monthlyTotalWithoutCoupon / 4;
		
		//Calculate monthly total and weekly average with coupon
		double discountValue = monthlyTotalWithoutCoupon * couponAmount;
		double monthlyTotalWithCoupon = monthlyTotalWithoutCoupon - discountValue;
		double weeklyAvgWithCoupon = monthlyTotalWithCoupon / 4;
		
		//Display results for monthly total and weekly average with and without coupon discount
		System.out.printf("Your monthly grocery bill without the coupon is: %.2f%n", monthlyTotalWithoutCoupon);
		System.out.printf("Your weekly average without the coupon is: %.2f%n", weeklyAvgWithoutCoupon);
		System.out.println(); //Print blank line to separate 
		System.out.printf("Your monthly grocery bill with the coupon is: %.2f%n", monthlyTotalWithCoupon);
		System.out.printf("Your weekly average with the coupon is: %.2f%n", weeklyAvgWithCoupon);
	}

}

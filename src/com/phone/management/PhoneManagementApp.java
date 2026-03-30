package com.phone.management;

import java.util.Scanner;

public class PhoneManagementApp {

	public static void main(String[] args) {
		
	       Scanner sc = new Scanner(System.in);

	        System.out.println("=====================================");
	        System.out.println("     PHONE MANAGEMENT APPLICATION");
	        System.out.println("=====================================");

	        System.out.print("Do you want to buy a phone? (Yes/No): ");
	        String choice = sc.next();

	        if (!choice.equalsIgnoreCase("Yes")) {
	            System.out.println("Thank you! Visit again.");
	            return;
	        }

	        System.out.println("\nChoose Brand:\n1. Samsung\n2. Apple");
	        int brandChoice = sc.nextInt();

	        Phone phone = null; // Polymorphism

	        if (brandChoice == 1) {
	            System.out.println("\nChoose Model:\n1. S23\n2. S23 Ultra\n3. Z Fold 5");
	            int modelChoice = sc.nextInt();
	            SamsungModel model = (modelChoice == 1) ? SamsungModel.S23 :
	                                 (modelChoice == 2) ? SamsungModel.S23_ULTRA : SamsungModel.Z_FOLD_5;

	            System.out.println("Choose Variant:\n1. 256GB\n2. 512GB\n3. 1TB");
	            int varChoice = sc.nextInt();
	            String variant = (varChoice == 1) ? "256GB" : (varChoice == 2) ? "512GB" : "1TB";

	            System.out.println("Choose Color:\n1. Black\n2. White\n3. Blue");
	            int colChoice = sc.nextInt();
	            String color = (colChoice == 1) ? "Black" : (colChoice == 2) ? "White" : "Blue";

	            phone = new Samsung(model, variant, color);
	        } else {
	            System.out.println("\nChoose Model:\n1. iPhone 16 Pro Max\n2. iPhone 17\n3. iPhone 17 Pro Max");
	            int modelChoice = sc.nextInt();
	            AppleModel model = (modelChoice == 1) ? AppleModel.IPHONE_16_PRO_MAX :
	                               (modelChoice == 2) ? AppleModel.IPHONE_17 : AppleModel.IPHONE_17_PRO_MAX;

	            System.out.println("Choose Variant:\n1. 256GB\n2. 512GB\n3. 1TB");
	            int varChoice = sc.nextInt();
	            String variant = (varChoice == 1) ? "256GB" : (varChoice == 2) ? "512GB" : "1TB";

	            System.out.println("Choose Color:\n1. Black\n2. White\n3. Orange");
	            int colChoice = sc.nextInt();
	            String color = (colChoice == 1) ? "Black" : (colChoice == 2) ? "White" : "Orange";

	            phone = new Apple(model, variant, color);
	        }

	        phone.displaySpecifications();
	        System.out.println("\nThank you for using the Phone Management Application!");
	        sc.close();
		
	}

}

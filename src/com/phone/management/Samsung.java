package com.phone.management;

public class Samsung extends Phone {
	  SamsungModel model;

	    public Samsung(SamsungModel model, String variant, String color) {
	        super(Brand.SAMSUNG, model.name(), variant, color);
	        this.model = model;
	    }

	    @Override
	    public void displaySpecifications() {
	        showBasicInfo();
	        System.out.println("Camera  : 200MP Quad Camera");
	        System.out.println("Battery : 5000 mAh");
	        System.out.println("Display : 6.8-inch AMOLED");
	        System.out.println("OS      : Android 14");
	        System.out.printf("Price   : ₹%.2f%n", calculatePrice());
	    }

	    @Override
	    public double calculatePrice() {
	        double price = 0;
	        switch (model) {
	            case S23: price = 85000; break;
	            case S23_ULTRA: price = 115000; break;
	            case Z_FOLD_5: price = 160000; break;
	        }

	        if (variant.equals("512GB")) price += 8000;
	        if (variant.equals("1TB")) price += 15000;

	        if (price > 120000) {
	            System.out.println("🎁 Offer: 5% Discount + Free Charger!");
	            price -= price * 0.05;
	        }

	        return price;
	    }
	}



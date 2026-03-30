package com.phone.management;

public class Apple extends Phone {
	  AppleModel model;

	    public Apple(AppleModel model, String variant, String color) {
	        super(Brand.APPLE, model.name(), variant, color);
	        this.model = model;
	    }

	    @Override
	    public void displaySpecifications() {
	        showBasicInfo();
	        System.out.println("Camera  : 48MP Triple Camera");
	        System.out.println("Battery : 4200 mAh");
	        System.out.println("Display : 6.7-inch OLED");
	        System.out.println("OS      : iOS 17");
	        System.out.printf("Price   : ₹%.2f%n", calculatePrice());
	    }

	    @Override
	    public double calculatePrice() {
	        double price = 0;
	        switch (model) {
	            case IPHONE_16_PRO_MAX: price = 135000; break;
	            case IPHONE_17: price = 145000; break;
	            case IPHONE_17_PRO_MAX: price = 155000; break;
	        }

	        if (variant.equals("512GB")) price += 10000;
	        if (variant.equals("1TB")) price += 18000;

	        if (price > 120000) {
	            System.out.println("🎁 Offer: 5% Discount + Free Charger!");
	            price -= price * 0.05;
	        }

	        return price;
	    }
}

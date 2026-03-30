package com.phone.management;

public abstract class Phone implements PhoneOperations {
	 protected Brand brand;
	    protected String modelName;
	    protected String variant;
	    protected String color;

	    public Phone(Brand brand, String modelName, String variant, String color) {
	        this.brand = brand;
	        this.modelName = modelName;
	        this.variant = variant;
	        this.color = color;
	    }

	    public void showBasicInfo() {
	        System.out.println("\n-----------------------------------");
	        System.out.println("Brand   : " + brand);
	        System.out.println("Model   : " + modelName);
	        System.out.println("Variant : " + variant);
	        System.out.println("Color   : " + color);
	    }

}

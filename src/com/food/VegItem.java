package com.food;
public class VegItem extends FootItem {
	    public VegItem(int id, String name, double price) {
	        super(id, name, price);
	    }
	    @Override
	    public double calculateDiscount() {
	        return getPrice() * 0.10;
	    }
	}

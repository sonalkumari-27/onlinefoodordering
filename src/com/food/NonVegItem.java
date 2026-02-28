package com.food;

public class NonVegItem extends FootItem {
	    public NonVegItem(int id, String name, double price) {
	        super(id, name, price);
	    }
	    @Override
	    public double calculateDiscount() {
	        return getPrice() * 0.05;
	    }
	}

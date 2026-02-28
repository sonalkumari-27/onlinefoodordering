package com.food;
	import java.util.ArrayList;
	import java.util.List;
	public class Order {
	    private List<FootItem> items = new ArrayList<>();
	    public void addItem(FootItem item) {
	        items.add(item);
	    }
	    public double calculateTotalBill() {
	        double total = 0;
	        for (FootItem item : items) {
	            double discount = item.calculateDiscount();
	            total += (item.getPrice() - discount);
	        }
	        return total;
	    }
	    public void displayItems() {
	        for (FootItem item : items) {
	            System.out.println(item.getName() + " - ₹" + item.getPrice());
	        }
	    }
	}


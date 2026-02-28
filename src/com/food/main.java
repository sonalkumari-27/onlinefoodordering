package com.food;
	public class main {
	    public static void main(String[] args) {
	        Order order = new Order();
	        FootItem veg1 = new VegItem(1, "Paneer  Masala", 250);
	        FootItem veg2 = new VegItem(2, "Veg Biryani", 80);
	        FootItem nonveg1 = new NonVegItem(3, "Chicken Biryani", 900);
	        order.addItem(veg1);
	        order.addItem(veg2);
	        order.addItem(nonveg1);
	        order.displayItems();
	        double total = order.calculateTotalBill();
	        System.out.println("Total Bill after discount: ₹" + total);
	    }
	}

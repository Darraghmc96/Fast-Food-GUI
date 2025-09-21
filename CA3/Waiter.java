package CA3;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import javax.swing.JTextArea;

public class Waiter extends Thread {

	private Restaurant restaurant;
	private Chef chef;
	private List<OrderItem> orders;
	private OrderItem currentOrder;
	private JTextArea textArea;

	
	// set restaurant chef and the text ares
	public Waiter(Restaurant restaurant, Chef chef, JTextArea textArea) {
		this.restaurant = restaurant;
		this.chef = chef;
		this.textArea = textArea;

	}
// set chef
	public void setChef(Chef chef) {
		this.chef = chef;
	}
// gets the order
	public OrderItem takeOrder() {
		return restaurant.getOrder(); // Retrieves and removes an order
	}

	
	// run method for the waiter thread
	public void run() {
		
		
		if (!chef.isAlive()) {
			chef.start(); // Start the chef if its not already alive
		}
		
		
		

		while (true) {  // This will keep the waiter running and taking orders
			
            currentOrder = takeOrder();  // Take the next order from the restaurant

            if (currentOrder == null) {  // No more orders
                System.out.println("No more orders.");
                break; // break the loop
            }
		
		if (currentOrder != null) {
			
			//restaurant.Log("\n====================================");
			restaurant.Log("\nWaiter takes order: " + currentOrder);

			synchronized (chef) {
				chef.setCurrentOrder(currentOrder); // Pass order to chef
				chef.notify(); // Wake up chef to start cooking
			}

			// Wait for the chef to prepare the order
			synchronized (chef) {
				try {
					chef.wait(); // Wait for the chef to finish preparing the meal
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
				}
			}

			
			restaurant.Log("Waiter serves: " + currentOrder);
			restaurant.Log("\nHave a nice day!...");

		}
	}
	
	}

}

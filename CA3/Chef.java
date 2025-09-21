package CA3;

import java.util.List;

public class Chef extends Thread {

	private Waiter waiter;
	private OrderItem currentOrder;
	private OrderItem order;
	private Restaurant restaurant;

	public Chef(Waiter waiter, Restaurant restaurant) {
		this.waiter = waiter;
		this.restaurant = restaurant;

	}

	public void setCurrentOrder(OrderItem order) {
		this.currentOrder = order; // Set the order to be prepared
	}

	//run method for the chef thread
	public void run() {
		
		
		try {
			while (true) { 
			synchronized (this) {
				try {
					wait(); // wait for the waiter thread
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
				}
			}
		

			
			
			restaurant.Log("Chef is preparing: " + currentOrder); 
			Thread.sleep(4000); // Simulate meal preparation time

			synchronized (this) {
				restaurant.Log("Chef has prepared: " + currentOrder);
				notify(); // Notify waiter that meal is ready
			}
			
			}
			

		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}
	

}

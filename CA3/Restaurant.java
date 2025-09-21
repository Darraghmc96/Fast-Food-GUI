package CA3;

/**
 * Darragh Mcmanus
 * c23410122
 * OOSD3 Assignment
 * 
 */

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

public class Restaurant {
	private List<OrderItem> orders;
    private JTextArea textArea;

	public Restaurant(JTextArea textArea) {

		orders = new ArrayList<>(); // collection for the orders
		this.textArea = textArea; //text area for gui
		
	}



	public synchronized void placeOrder(OrderItem order) {
		orders.add(order); //add orders to the collection
	}

	public synchronized OrderItem getOrder() {
		
		if (orders.isEmpty()) {
	        return null;  // Return null if there are no orders in the list
	    }
		
		return orders.remove(0); // Remove and return the first order

	}
	

	
	public void startService()
	{
		Waiter waiter = new Waiter(this, null, textArea); // waiter Thread
		Chef chef = new Chef(waiter,this); // chef Thread
		
		
		// start threads
		waiter.setChef(chef);
		waiter.start();
	}
	
	
	//method that updates the text area in the gui
    public void Log(String msg) {
        SwingUtilities.invokeLater(() -> textArea.append(msg + "\n"));
    }
	

	public static void main(String[] args)
	{
		new Gui(); // start the Gui
	}

}

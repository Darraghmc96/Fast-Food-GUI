package CA3;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class Gui extends JFrame {
	
	private JLabel imageLabel; 
	private Icon icon;
	private  Restaurant restaurant;
	private JTextArea textArea;
	private OrderItem currentOrder;
	private Waiter waiter;
	
	
	public Gui()
	{
		frame1();
	}
	
	
	
	public void frame1() 
	{
	    
		// start order screen
	    JFrame frame = new JFrame();
	    frame.setTitle("Start Menu");
	    
	    frame.setSize(600,600);
	    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    frame.setResizable(false);
	    frame.setLayout(new BorderLayout());
	    
	    //image
	    ImageIcon originalIcon = new ImageIcon("C:\\Users\\darra\\OneDrive - Technological University Dublin\\OOSD3\\CA3\\src\\img.jpeg"); // Check image path
	   

        Image image = originalIcon.getImage();
        Image scaledImage = image.getScaledInstance(600, 600, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImage);

        JLabel imageLabel = new JLabel(scaledIcon);
        imageLabel.setHorizontalAlignment(JLabel.CENTER);
      
        
        // start order which takes it to frame2
        JButton startButton = new JButton("Start Order");
        startButton.setFont(new Font("Arial", Font.ITALIC, 35));
        startButton.setForeground(Color.RED);
        startButton.setBackground(Color.yellow);
       
        
        // Add components to frame
        frame.add(imageLabel, BorderLayout.CENTER);
        frame.add(startButton, BorderLayout.SOUTH);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
        
        
       
        
       
        
        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose(); // Close the current frame
                frame2();// call frame2
            }
        });   
        
        
	}
        
        
	
	
	
	public void frame2()
	{
		
		// fast food menu
		JFrame frame2 = new JFrame("Fast Food");
        frame2.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame2.setSize(800, 600);
        frame2.setLayout(new BorderLayout());
        frame2.getContentPane().setBackground(Color.MAGENTA);
        // Panel for images
        JPanel imagePanel = new JPanel(new FlowLayout());
        		//(new GridLayout(1, 3, 10, 0)); // Grid layout for equal spacing
       // imagePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); // Padding

        // Load images
        ImageIcon img1 = new ImageIcon("C:\\Users\\darra\\OneDrive - Technological University Dublin\\OOSD3\\CA3\\burger1.png "); 
        ImageIcon img2 = new ImageIcon("C:\\Users\\darra\\OneDrive - Technological University Dublin\\OOSD3\\CA3\\chicken1.png");
       ImageIcon img3 = new ImageIcon("C:\\Users\\darra\\OneDrive - Technological University Dublin\\OOSD3\\CA3\\french.png");
       ImageIcon img4 = new ImageIcon("C:\\Users\\darra\\OneDrive - Technological University Dublin\\OOSD3\\CA3\\slice.png");
       
       
       Image resizedImg = img1.getImage().getScaledInstance(200, 180, Image.SCALE_SMOOTH); 
       ImageIcon resizedIcon = new ImageIcon(resizedImg); 
     
       
       Image resizedImg2 = img2.getImage().getScaledInstance(200, 180, Image.SCALE_SMOOTH); 
       ImageIcon resizedIcon2 = new ImageIcon(resizedImg2);
       
       Image resizedImg3 = img3.getImage().getScaledInstance(200, 180, Image.SCALE_SMOOTH); 
       ImageIcon resizedIcon3 = new ImageIcon(resizedImg3);
       
       Image resizedImg4 = img4.getImage().getScaledInstance(200, 180, Image.SCALE_SMOOTH); 
       ImageIcon resizedIcon4 = new ImageIcon(resizedImg4);
       
       
       
       // Create buttons for images
        JButton btn1 = new JButton(resizedIcon);
        JButton btn2 = new JButton(resizedIcon2);
        JButton btn3 = new JButton(resizedIcon3);
        JButton btn4 = new JButton(resizedIcon4);

        // Remove button backgrounds and borders for a cleaner look
     
        btn1.setContentAreaFilled(false);
        btn2.setContentAreaFilled(false);
        btn3.setContentAreaFilled(false);
        btn4.setContentAreaFilled(false);
        
        JTextArea textArea = new JTextArea(4, 20);
        restaurant = new Restaurant(textArea);
        
        
        //action listeners for each button
        btn1.addActionListener(event -> burgerDialog("Do you want to order the burger?"));
        btn2.addActionListener(event -> chickenDialog("Do you want to order the chicken?"));
        btn3.addActionListener(event -> chipsDialog("Do you want to order the fries?"));
        btn4.addActionListener(event -> pizzaDialog("Do you want to order the pizza slice?"));
        
        
        
        // Add buttons to the image panel
        imagePanel.add(btn1);
        imagePanel.add(btn2);
        imagePanel.add(btn3);
        imagePanel.add(btn4);
        imagePanel.setBackground(Color.RED);
        // Create a text area
        
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        
        
      
        textArea.setText("==========================\nWelcome to the Darragh's Fast Food!!! \nCreate your order......\n=========================");
      
        
     // Change font (Font name, style, size)
        textArea.setFont(new Font("Arial", Font.BOLD,15));  

        // Change text color
        textArea.setForeground(Color.RED); 

        // Scroll pane for text area
        JScrollPane scrollPane = new JScrollPane(textArea);
        
        // top panel with logo
        JPanel logoPanel = new JPanel(new FlowLayout());
        logoPanel.setBackground(Color.WHITE);
        
        
        ImageIcon img5 = new ImageIcon("C:\\Users\\darra\\OneDrive - Technological University Dublin\\OOSD3\\CA3\\logo.png ");
        
        
        Image resizedImg5 = img5.getImage().getScaledInstance(500, 85, Image.SCALE_SMOOTH); 
        ImageIcon resizedIcon5 = new ImageIcon(resizedImg5); 
        
     // Add image to JLabel
        JLabel logoLabel = new JLabel(resizedIcon5);

        
        logoPanel.add(logoLabel);
        
        

        // Add components to frame
        frame2.add(logoPanel,BorderLayout.NORTH);
        frame2.add(imagePanel, BorderLayout.CENTER);
        frame2.add(scrollPane, BorderLayout.SOUTH);

        // Show second frame
        frame2.setVisible(true);
        frame2.setSize(600,600);
        frame2.setLocationRelativeTo(null);
	}
	
	
	
	// confirmation dialog for each of the menu items . if confirmed the order is added to the collection and the threads are started
	
    public void burgerDialog(String message) {
     int response = JOptionPane.showConfirmDialog(null, message, "Order Confirmation", JOptionPane.YES_NO_OPTION);
     if (response == JOptionPane.YES_OPTION) {
    	 
    	
    	 
    	
    	 OrderItem order = new OrderItem("Burger");
    	 restaurant.placeOrder(order);
    	
    	 //System.out.println("Order placed: " + order.getOrderItem()); // Debugging order name
    	 
        restaurant.startService(); // Start service with Waiter and Chef threads
       // System.out.println("Service started!");
    	 
     } else if (response == JOptionPane.NO_OPTION) {
        
    	
    	 restaurant.Log("\nOrder was not placed...");
    	 
     }
 }
    
    public void chickenDialog(String message) {
        int response = JOptionPane.showConfirmDialog(null, message, "Order Confirmation", JOptionPane.YES_NO_OPTION);
        if (response == JOptionPane.YES_OPTION) {
       	
       	
       	 
       	
       	 OrderItem order = new OrderItem("chicken");
       	 restaurant.placeOrder(order);
       	
       	// System.out.println("Order placed: " + order.getOrderItem()); // Debugging order name
       	 
           restaurant.startService(); // Start service with Waiter and Chef threads
          // System.out.println("Service started!");
       	 
        } else if (response == JOptionPane.NO_OPTION) {
           
       	
        	 restaurant.Log("\nOrder was not placed...");
       	 
        }
    }
    
    public void chipsDialog(String message) {
        int response = JOptionPane.showConfirmDialog(null, message, "Order Confirmation", JOptionPane.YES_NO_OPTION);
        if (response == JOptionPane.YES_OPTION) {
       	
       	
       	 
       	
       	 OrderItem order = new OrderItem("Chips");
       	 restaurant.placeOrder(order);
       	
       	// System.out.println("Order placed: " + order.getOrderItem()); // Debugging order name
       	 
           restaurant.startService(); // Start service with Waiter and Chef threads
         //  System.out.println("Service started!");
       	 
        } else if (response == JOptionPane.NO_OPTION) {
           
       	
       	 restaurant.Log("\nOrder was not placed...");
       	 
        }
    }
    
    public void pizzaDialog(String message) {
    	
    	
        int response = JOptionPane.showConfirmDialog(null, message, "Order Confirmation", JOptionPane.YES_NO_OPTION);
        if (response == JOptionPane.YES_OPTION) {
       	
       	
       	 OrderItem order = new OrderItem("Pizza");
       	
       	 
       	 restaurant.placeOrder(order);
           restaurant.startService(); // Start service with Waiter and Chef threads
          // System.out.println("Service started!");
       	 
        } else if (response == JOptionPane.NO_OPTION) {
           
       	
        	 restaurant.Log("\nOrder was not placed...");
       	 
        }
    }

}

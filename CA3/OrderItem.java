package CA3;

public class OrderItem {
	
	private String orderItems;
	
	
	public OrderItem()
	{
		this.orderItems = "";
	}
	
	public OrderItem(String orderItems)
	{
		this.orderItems = orderItems;
	}
	
	public String getOrderItem()
	{
		return orderItems;
		
	}
	
	public void setOrderItem(String orderItems)
	{
		this.orderItems = orderItems;
	}
	
	public String toString() {
        return orderItems;
    }

}


public class Refrigerator extends Product {
	private String doorDesign;
	private String color;
	private double capacity;
	
	public Refrigerator(String name, int quantity, double price, int itemNumber, String design, String color, double capacity) {
		super(name, quantity, price, itemNumber);
		doorDesign = design;
		this.color = color;
		this.capacity = capacity;
	}

	public String getDoorDesign() {
		return doorDesign;
	}

	public void setDoorDesign(String doorDesign) {
		this.doorDesign = doorDesign;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public double getCapacity() {
		return capacity;
	}

	public void setCapacity(double capacity) {
		this.capacity = capacity;
	}
	
	public String toString() {
		String str = "";
		str += "Item number\t: " + getItem_number();
		str += "\nProduct name\t: " + getName();
		str += "\nDoor design\t: " + doorDesign;
		str += "\nColor\t\t: " + color;
		str += "\nCapacity (in Litres): " + String.format("%.1f", getCapacity());
		str += "\nQuantity available: " + getQuantityAvailable();
		str += "\nPrice (RM)\t:" + String.format("%.2f", getPrice());
		str += "\nInventory value (RM): " + String.format("%.2f", getInventoryValue());
		str += "\nProduct status\t: " + (getStatus() ? "Active" : "Inactive");
		
		return str;
	}
}

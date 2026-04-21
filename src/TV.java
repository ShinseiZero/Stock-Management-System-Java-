
public class TV extends Product {
	private String screenType;
	private int resolution;
	private int displaySize;
	
	public TV(String name, int quantity, double price, int itemNumber, String screenType, int resolution, int displaySize) {
		super(name, quantity, price, itemNumber);
		this.screenType = screenType;
		this.resolution = resolution;
		this.displaySize = displaySize;
	}

	public String getScreenType() {
		return screenType;
	}

	public void setScreenType(String screenType) {
		this.screenType = screenType;
	}

	public int getResolution() {
		return resolution;
	}

	public void setResolution(int resolution) {
		this.resolution = resolution;
	}

	public int getDisplaySize() {
		return displaySize;
	}

	public void setDisplaySize(int displaySize) {
		this.displaySize = displaySize;
	}

	public String toString() {
		String str = "";
		str += "Item number\t: " + getItem_number();
		str += "\nProduct name\t: " + getName();
		str += "\nScreen type\t: " + getScreenType();
		str += "\nResolution\t: " + getResolution();
		str += "\nDisplay size\t: " + getDisplaySize();
		str += "\nQuantity available: " + getQuantityAvailable();
		str += "\nPrice (RM)\t: " + String.format("%.2f", getPrice());
		str += "\nInventory value (RM): " + String.format("%.2f", getInventoryValue());
		str += "\nProduct status\t: " + (getStatus() ? "Active" : "Inactive");
		
		return str;
	}
}

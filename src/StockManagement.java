import java.util.Date;
import java.util.Scanner;

public class StockManagement {
	
	public static int getInput(Scanner input, String message, int min, int max) {
		while(true) {
			try {
				System.out.print(message);
				int value = Integer.parseInt(input.nextLine());
				if(value < min || value > max) {
					System.out.println("Please only enter valid value!");
				}else {
					return value;
				}
			}
			catch(Exception e) {
				System.out.println("Please only enter Integers!");
			}
		}
	}
	
	public static String getInput(Scanner input, String type) {
		while(true) {
			String value;
			try {
				if(type.toLowerCase() == "int") {
					value = String.valueOf(input.nextInt());
					input.nextLine();
				}
				else if(type.toLowerCase() == "double") {
					value = String.valueOf(input.nextDouble());
					input.nextLine();
				}
				else {
					return input.nextLine();
				}
				return value;
			}
			catch (Exception e){
				System.out.println("Invalid input. Please reenter a " + type + " value!");
				input.nextLine();
			}
		}
	}
	
	
	public static int getMaxProduct(Scanner input) {
		System.out.println("How many products to store? : ");
		int value = Integer.parseInt(getInput(input, "int"));
		
		if(value < 0) {
			System.out.println("Enter only positive values!");
			return 0;
		}
		return value;
	}
	
	public static int selectProduct(Product[] arr, Scanner input) {
		for(int i = 0; i < arr.length; i++) {
			System.out.println(i + ". " + arr[i].getName());
		}
		return getInput(input, "Please select a product: ", 0, arr.length - 1);
	}
	
	public static int displayMenu(Scanner input) {
		System.out.println("1. View products");
		System.out.println("2. Add stock");
		System.out.println("3. Deduct stock");
		System.out.println("4. Discontinue Product");
		System.out.println("0. Exit");
		return getInput(input, "Please enter a menu option: ", 0, 4);
	}
	
	
	public static void addStock(Product [] arr, Scanner input) {
		int productSelected = selectProduct(arr, input);
		int value = getInput(input,"How many quantity to add: ", 0, Integer.MAX_VALUE);
		arr[productSelected].addQuantityAvailable(value);
	}
	
	public static void deductStock(Product [] arr, Scanner input) {
		int productSelected = selectProduct(arr, input);
		int value = getInput(input,"How many quantity to deduct: ", 0, Integer.MAX_VALUE);
		arr[productSelected].deductQuantityAvailable(Math.min(value, arr[productSelected].getQuantityAvailable()));
	}
	
	
	public static void setStatus(Product [] arr, Scanner input) {
		int productSelected = selectProduct(arr, input);
		arr[productSelected].setStatus(false);
	}
	
	public static void handleMenu(int choice, Product [] arr, Scanner input) {
		switch(choice) {
			case 0:
				break;
			case 1:
				displayContents(arr);
				break;
			case 2:
				addStock(arr, input);
				break;
			case 3:
				deductStock(arr, input);
				break;
			case 4:
				setStatus(arr, input);
				break;
			default:
				break;
		};
	}
	
	public static void addProduct(Product [] arr, Scanner input, int index) {
		System.out.println("1. Refrigerator");
		System.out.println("2. TV");
		int choice = getInput(input, "Choose a product to add: ", 1, 2);

		if(choice == 1) addRefrigerator(arr, input, index);
		else if(choice == 2) addTV(arr, input, index);
	}
	
	public static void addRefrigerator(Product [] arr, Scanner input, int index) {
		String name, design, color;
		double capacity, price;
		int quantityAvailable, itemNumber;

		System.out.println("Enter the product name: ");
		name = input.nextLine();

		System.out.println("Enter the door design: ");
		design = input.nextLine();

		System.out.println("Enter the color: ");
		color = input.nextLine();

		System.out.println("Enter the capacity (in Litres): ");
		capacity = Double.parseDouble(getInput(input, "double"));

		System.out.println("Enter the quantity available: ");
		quantityAvailable = Integer.parseInt(getInput(input, "int"));

		System.out.println("Enter the price: ");
		price = Double.parseDouble(getInput(input, "double"));

		System.out.println("Enter the item number: ");
		itemNumber = Integer.parseInt(getInput(input, "int"));
		
		Refrigerator temp = new Refrigerator(name, quantityAvailable, price, itemNumber, design, color, capacity);
		
		arr[index] = temp;
	}
	
	public static void addTV(Product [] arr, Scanner input, int index) {
		String name, screenType;
		double price;
		int resolution, displaySize, quantityAvailable, itemNumber;
		
		System.out.println("Enter the product name: ");
		name = input.nextLine();

		System.out.println("Enter the screen type: ");
		screenType = input.nextLine();

		System.out.println("Enter the resolution: ");
		resolution = Integer.parseInt(getInput(input, "int"));

		System.out.println("Enter the display size: ");
		displaySize = Integer.parseInt(getInput(input, "int"));

		System.out.println("Enter the quantity available: ");
		quantityAvailable = Integer.parseInt(getInput(input, "int"));

		System.out.println("Enter the price: ");
		price = Double.parseDouble(getInput(input, "double"));

		System.out.println("Enter the item number: ");
		itemNumber = Integer.parseInt(getInput(input, "int"));
		
		TV temp = new TV(name, quantityAvailable, price, itemNumber, screenType, resolution, displaySize);
		
		arr[index] = temp;
	}
	
	public static void displayContents(Product [] arr) {
		for(Product product : arr) {
			System.out.println(product.toString());
			System.out.println();
		}
	}
	
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		UserInfo user = new UserInfo();
		System.out.println("Welcome to SMS");
		System.out.println("Current date and time: ");
		

		user.promptName();
		
		
		int choice;
		do {
			System.out.println("1. Add product");
			System.out.println("0. Exit");
			choice = getInput(input, "Please enter a menu option: ", 0, 1);
			
			if(choice == 0) break;
			
			int count = getMaxProduct(input);
			
			Product arr[] = new Product[count];
			
			for(int i = 0; i < count; i++) {
				System.out.println("Item " + (i+1));
				addProduct(arr, input, i);
			}
			
			int menuChoice = displayMenu(input);
			
			while(menuChoice != 0) {
				handleMenu(menuChoice, arr, input);
				menuChoice = displayMenu(input);
			}
			choice = 0;
		}
		while(choice != 0);
		
		System.out.println("Goodbye user, here are your details!");
		System.out.println("Name: " + user.getName());
		System.out.println("UserId: " + user.getUserId());		
	}
}

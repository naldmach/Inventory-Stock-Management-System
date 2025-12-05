import java.util.Scanner;

/**
 * Inventory / Stock Management System (Java Console MVP)
 * A simple console-based program for managing inventory items during a single session.
 */
public class InventoryManagementSystem {
    // Parallel arrays to store inventory data
    private static final int MAX_ITEMS = 100;
    private static String[] itemCodes = new String[MAX_ITEMS];
    private static String[] itemNames = new String[MAX_ITEMS];
    private static int[] quantities = new int[MAX_ITEMS];
    private static double[] prices = new double[MAX_ITEMS];
    private static int itemCount = 0;
    
    private static Scanner scanner = new Scanner(System.in);
    
    /**
     * Main method - entry point of the program
     */
    public static void main(String[] args) {
        System.out.println("=== Inventory / Stock Management System ===");
        System.out.println("Welcome! Please select an option from the menu.\n");
        
        // Main loop - keeps running until user chooses Exit
        while (true) {
            showMenu();
            int choice = getMenuChoice();
            
            // Switch statement to handle menu options
            switch (choice) {
                case 1:
                    addItem();
                    break;
                case 2:
                    removeItem();
                    break;
                case 3:
                    updateStockQuantity();
                    break;
                case 4:
                    updateItemPrice();
                    break;
                case 5:
                    showInventory();
                    break;
                case 6:
                    computeTotalValue();
                    break;
                case 7:
                    showLowStock();
                    break;
                case 8:
                    System.out.println("\nThank you for using the Inventory Management System!");
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            
            System.out.println(); // Add spacing between menu displays
        }
    }
    
    /**
     * Displays the main menu options
     */
    private static void showMenu() {
        System.out.println("----------------------------------------");
        System.out.println("MENU:");
        System.out.println("1. Add Item");
        System.out.println("2. Remove Item");
        System.out.println("3. Update Stock Quantity");
        System.out.println("4. Update Item Price");
        System.out.println("5. Show Inventory List");
        System.out.println("6. Compute Total Inventory Value");
        System.out.println("7. Show Low-Stock Items");
        System.out.println("8. Exit");
        System.out.println("----------------------------------------");
        System.out.print("Enter your choice (1-8): ");
    }
    
    /**
     * Gets and validates menu choice from user
     * @return validated menu choice (1-8)
     */
    private static int getMenuChoice() {
        while (true) {
            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                if (choice >= 1 && choice <= 8) {
                    return choice;
                } else {
                    System.out.print("Invalid choice. Please enter a number between 1 and 8: ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number between 1 and 8: ");
            }
        }
    }
    
    /**
     * Adds a new item to the inventory
     * Validates: quantity >= 0, price >= 0, unique item code
     */
    private static void addItem() {
        // Check if arrays are full
        if (itemCount >= MAX_ITEMS) {
            System.out.println("\nError: Inventory is full. Cannot add more items (maximum: " + MAX_ITEMS + ").");
            return;
        }
        
        System.out.println("\n--- Add New Item ---");
        
        // Get item code
        System.out.print("Enter item code: ");
        String code = scanner.nextLine().trim();
        
        // Validate item code is not empty
        if (code.isEmpty()) {
            System.out.println("Error: Item code cannot be empty.");
            return;
        }
        
        // Check if item code already exists using for loop
        boolean codeExists = false;
        for (int i = 0; i < itemCount; i++) {
            if (itemCodes[i] != null && itemCodes[i].equalsIgnoreCase(code)) {
                codeExists = true;
                break;
            }
        }
        
        if (codeExists) {
            System.out.println("Error: Item code '" + code + "' already exists. Please use a different code.");
            return;
        }
        
        // Get item name
        System.out.print("Enter item name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Error: Item name cannot be empty.");
            return;
        }
        
        // Get quantity with validation
        int quantity = getNonNegativeInt("Enter quantity: ");
        if (quantity < 0) {
            System.out.println("Error: Quantity cannot be negative.");
            return;
        }
        
        // Get price with validation
        double price = getNonNegativeDouble("Enter price: ");
        if (price < 0) {
            System.out.println("Error: Price cannot be negative.");
            return;
        }
        
        // Store the item in arrays
        itemCodes[itemCount] = code;
        itemNames[itemCount] = name;
        quantities[itemCount] = quantity;
        prices[itemCount] = price;
        itemCount++;
        
        System.out.println("Item added successfully!");
    }
    
    /**
     * Removes an item from the inventory by item code
     */
    private static void removeItem() {
        System.out.println("\n--- Remove Item ---");
        
        if (itemCount == 0) {
            System.out.println("Inventory is empty. No items to remove.");
            return;
        }
        
        System.out.print("Enter item code to remove: ");
        String code = scanner.nextLine().trim();
        
        // Search for the item using for loop
        int foundIndex = -1;
        for (int i = 0; i < itemCount; i++) {
            if (itemCodes[i] != null && itemCodes[i].equalsIgnoreCase(code)) {
                foundIndex = i;
                break;
            }
        }
        
        // If found, remove it by shifting elements left
        if (foundIndex != -1) {
            // Shift all elements after foundIndex one position left
            for (int i = foundIndex; i < itemCount - 1; i++) {
                itemCodes[i] = itemCodes[i + 1];
                itemNames[i] = itemNames[i + 1];
                quantities[i] = quantities[i + 1];
                prices[i] = prices[i + 1];
            }
            
            // Clear the last element
            itemCodes[itemCount - 1] = null;
            itemNames[itemCount - 1] = null;
            quantities[itemCount - 1] = 0;
            prices[itemCount - 1] = 0.0;
            
            itemCount--;
            System.out.println("Item '" + code + "' removed successfully!");
        } else {
            System.out.println("Error: Item code '" + code + "' not found.");
        }
    }
    
    /**
     * Updates the stock quantity of an existing item
     * Allows user to add to quantity or set a new quantity
     */
    private static void updateStockQuantity() {
        System.out.println("\n--- Update Stock Quantity ---");
        
        if (itemCount == 0) {
            System.out.println("Inventory is empty. No items to update.");
            return;
        }
        
        System.out.print("Enter item code: ");
        String code = scanner.nextLine().trim();
        
        // Search for the item using for loop
        int foundIndex = -1;
        for (int i = 0; i < itemCount; i++) {
            if (itemCodes[i] != null && itemCodes[i].equalsIgnoreCase(code)) {
                foundIndex = i;
                break;
            }
        }
        
        if (foundIndex == -1) {
            System.out.println("Error: Item code '" + code + "' not found.");
            return;
        }
        
        // Show current quantity
        System.out.println("Current quantity: " + quantities[foundIndex]);
        System.out.println("1. Add to current quantity");
        System.out.println("2. Set new quantity");
        System.out.print("Choose option (1 or 2): ");
        
        int option;
        while (true) {
            try {
                option = Integer.parseInt(scanner.nextLine().trim());
                if (option == 1 || option == 2) {
                    break;
                } else {
                    System.out.print("Invalid option. Please enter 1 or 2: ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter 1 or 2: ");
            }
        }
        
        int newQuantity;
        if (option == 1) {
            // Add to current quantity
            int addAmount = getNonNegativeInt("Enter amount to add: ");
            newQuantity = quantities[foundIndex] + addAmount;
        } else {
            // Set new quantity
            newQuantity = getNonNegativeInt("Enter new quantity: ");
        }
        
        // Validate that result is not negative
        if (newQuantity < 0) {
            System.out.println("Error: Quantity cannot be negative.");
            return;
        }
        
        quantities[foundIndex] = newQuantity;
        System.out.println("Stock quantity updated successfully! New quantity: " + newQuantity);
    }
    
    /**
     * Updates the price of an existing item
     */
    private static void updateItemPrice() {
        System.out.println("\n--- Update Item Price ---");
        
        if (itemCount == 0) {
            System.out.println("Inventory is empty. No items to update.");
            return;
        }
        
        System.out.print("Enter item code: ");
        String code = scanner.nextLine().trim();
        
        // Search for the item using for loop
        int foundIndex = -1;
        for (int i = 0; i < itemCount; i++) {
            if (itemCodes[i] != null && itemCodes[i].equalsIgnoreCase(code)) {
                foundIndex = i;
                break;
            }
        }
        
        if (foundIndex == -1) {
            System.out.println("Error: Item code '" + code + "' not found.");
            return;
        }
        
        // Show current price
        System.out.println("Current price: ₱" + String.format("%.2f", prices[foundIndex]));
        
        // Get new price with validation
        double newPrice = getNonNegativeDouble("Enter new price: ");
        if (newPrice < 0) {
            System.out.println("Error: Price cannot be negative.");
            return;
        }
        
        prices[foundIndex] = newPrice;
        System.out.println("Price updated successfully! New price: ₱" + String.format("%.2f", newPrice));
    }
    
    /**
     * Displays all items in the inventory
     */
    private static void showInventory() {
        System.out.println("\n--- Inventory List ---");
        
        if (itemCount == 0) {
            System.out.println("Inventory is empty.");
            return;
        }
        
        // Print header
        System.out.printf("%-15s %-25s %-12s %-12s%n", "Item Code", "Item Name", "Quantity", "Price");
        System.out.println("----------------------------------------------------------------");
        
        // Loop through arrays and print each item
        for (int i = 0; i < itemCount; i++) {
            if (itemCodes[i] != null) {
                System.out.printf("%-15s %-25s %-12d ₱%-11.2f%n", 
                    itemCodes[i], 
                    itemNames[i], 
                    quantities[i], 
                    prices[i]);
            }
        }
        
        System.out.println("----------------------------------------------------------------");
        System.out.println("Total items: " + itemCount);
    }
    
    /**
     * Computes and displays the total inventory value
     * Formula: total_value = Σ(quantity[i] * price[i])
     */
    private static void computeTotalValue() {
        System.out.println("\n--- Total Inventory Value ---");
        
        if (itemCount == 0) {
            System.out.println("Inventory is empty. Total value: ₱0.00");
            return;
        }
        
        double total = 0.0;
        
        // Loop through arrays and sum quantity * price for each item
        for (int i = 0; i < itemCount; i++) {
            if (itemCodes[i] != null) {
                total += quantities[i] * prices[i];
            }
        }
        
        System.out.printf("Total Inventory Value: ₱%.2f%n", total);
    }
    
    /**
     * Displays items whose quantity is below a given threshold
     */
    private static void showLowStock() {
        System.out.println("\n--- Low-Stock Items ---");
        
        if (itemCount == 0) {
            System.out.println("Inventory is empty.");
            return;
        }
        
        // Get threshold from user
        int threshold = getNonNegativeInt("Enter low-stock threshold: ");
        
        boolean foundLowStock = false;
        
        // Loop through arrays to find low-stock items
        for (int i = 0; i < itemCount; i++) {
            if (itemCodes[i] != null && quantities[i] < threshold) {
                if (!foundLowStock) {
                    // Print header on first low-stock item found
                    System.out.printf("%n%-15s %-25s %-12s %-12s%n", "Item Code", "Item Name", "Quantity", "Price");
                    System.out.println("----------------------------------------------------------------");
                    foundLowStock = true;
                }
                System.out.printf("%-15s %-25s %-12d ₱%-11.2f%n", 
                    itemCodes[i], 
                    itemNames[i], 
                    quantities[i], 
                    prices[i]);
            }
        }
        
        if (!foundLowStock) {
            System.out.println("No low-stock items found (all items have quantity >= " + threshold + ").");
        } else {
            System.out.println("----------------------------------------------------------------");
        }
    }
    
    /**
     * Helper method to get a non-negative integer from user
     * @param prompt The prompt message to display
     * @return A non-negative integer value
     */
    private static int getNonNegativeInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value >= 0) {
                    return value;
                } else {
                    System.out.println("Error: Value cannot be negative. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid input. Please enter a valid number.");
            }
        }
    }
    
    /**
     * Helper method to get a non-negative double from user
     * @param prompt The prompt message to display
     * @return A non-negative double value
     */
    private static double getNonNegativeDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(scanner.nextLine().trim());
                if (value >= 0) {
                    return value;
                } else {
                    System.out.println("Error: Value cannot be negative. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid input. Please enter a valid number.");
            }
        }
    }
}


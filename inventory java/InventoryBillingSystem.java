import java.util.*;

class InventoryItem {
    int id;
    String name;
    int quantity;
    double price;

    InventoryItem(int id, String name, int quantity, double price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }
}

public class InventoryBillingSystem {
    static Scanner sc = new Scanner(System.in);
    static Map<Integer, InventoryItem> inventory = new HashMap<>();
    static int itemIdCounter = 1;

    static final String USERNAME = "admin";
    static final String PASSWORD = "admin123";

    public static void main(String[] args) {
        System.out.println("==== Welcome to Inventory and Billing System ====");

        if (!login()) {
            System.out.println("Login failed. Exiting...");
            return;
        }

        boolean exit = false;
        while (!exit) {
            System.out.println("\nMain Menu:");
            System.out.println("1. Manage Inventory");
            System.out.println("2. Create Bill");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    manageInventory();
                    break;
                case 2:
                    createBill();
                    break;
                case 3:
                    exit = true;
                    System.out.println("Thank you! Goodbye.");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static boolean login() {
        System.out.print("Username: ");
        String user = sc.nextLine();
        System.out.print("Password: ");
        String pass = sc.nextLine();

        if (USERNAME.equals(user) && PASSWORD.equals(pass)) {
            System.out.println("Login successful!");
            return true;
        }
        System.out.println("Invalid username or password.");
        return false;
    }

    private static void manageInventory() {
        boolean back = false;
        while (!back) {
            System.out.println("\nInventory Menu:");
            System.out.println("1. Add Item");
            System.out.println("2. View Inventory");
            System.out.println("3. Back");
            System.out.print("Enter choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addItem();
                    break;
                case 2:
                    viewInventory();
                    break;
                case 3:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void addItem() {
        System.out.print("Enter item name: ");
        String name = sc.nextLine();
        System.out.print("Enter quantity: ");
        int quantity = Integer.parseInt(sc.nextLine());
        System.out.print("Enter price per unit: ");
        double price = Double.parseDouble(sc.nextLine());

        InventoryItem item = new InventoryItem(itemIdCounter++, name, quantity, price);
        inventory.put(item.id, item);

        System.out.println("Item added successfully with ID: " + item.id);
    }

    private static void viewInventory() {
        if (inventory.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }

        System.out.println("\nCurrent Inventory:");
        System.out.printf("%-5s %-20s %-10s %-10s%n", "ID", "Name", "Quantity", "Price");
        for (InventoryItem item : inventory.values()) {
            System.out.printf("%-5d %-20s %-10d %-10.2f%n", item.id, item.name, item.quantity, item.price);
        }
    }

    private static void createBill() {
        if (inventory.isEmpty()) {
            System.out.println("Inventory is empty. Cannot create bill.");
            return;
        }

        Map<InventoryItem, Integer> billItems = new LinkedHashMap<>();
        boolean done = false;

        while (!done) {
            viewInventory();
            System.out.print("Enter item ID to add to bill (0 to finish): ");
            int id = Integer.parseInt(sc.nextLine());

            if (id == 0) {
                done = true;
                continue;
            }

            InventoryItem item = inventory.get(id);
            if (item == null) {
                System.out.println("Invalid item ID.");
                continue;
            }

            System.out.print("Enter quantity: ");
            int qty = Integer.parseInt(sc.nextLine());

            if (qty > item.quantity) {
                System.out.println("Not enough stock. Available quantity: " + item.quantity);
                continue;
            }

            billItems.put(item, billItems.getOrDefault(item, 0) + qty);
        }

        if (billItems.isEmpty()) {
            System.out.println("No items added to bill.");
            return;
        }

        double total = 0;
        System.out.println("\n--- Bill ---");
        System.out.printf("%-20s %-10s %-10s %-10s%n", "Item", "Qty", "Unit Price", "Total");

        for (Map.Entry<InventoryItem, Integer> entry : billItems.entrySet()) {
            InventoryItem item = entry.getKey();
            int qty = entry.getValue();
            double lineTotal = qty * item.price;
            total += lineTotal;

            System.out.printf("%-20s %-10d %-10.2f %-10.2f%n", item.name, qty, item.price, lineTotal);

            // Deduct from inventory
            item.quantity -= qty;
        }

        System.out.printf("Grand Total: %.2f%n", total);
        System.out.println("Thank you for your purchase!");
    }
}

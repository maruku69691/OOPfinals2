import java.util.ArrayList;
import java.util.Scanner;

// CLASS: Staff (inherits from User)
// SYSTEM FLOW: Created in Main after a successful staff login.
// Staff can view orders, add food stock, and update order status.
// Staff is a type of User, so it uses "extends User".
// Staff manages the orders and food stock.
// It uses the shared list from Main class instead of creating its own lists.
public class Staff extends User {

    // Constructor: creates a staff member with a name.
    // super(...) sends the name to the User constructor.
    public Staff(String userName) {
        super(userName);
    }

    // FLOW: Shown repeatedly until Staff chooses [5] Logout.
    // Displays the staff menu.
    // @Override means we replace the abstract displayMenu() from User.
    @Override
    public void displayMenu() {
        System.out.println("========================================");
        System.out.println("         ===== STAFF MENU =====");
        System.out.println("========================================");
        System.out.println("[1] Pending Orders");
        System.out.println("[2] All Orders");
        System.out.println("[3] Manage Stock");
        System.out.println("[4] Update Order Status");
        System.out.println("[5] Logout");
    }

    // FLOW (Staff Menu [1])
    // Displays only the orders that have the status "Pending".
    // The orders list is the shared list from Main.
    public void displayPendingOrders(ArrayList<Order> orders) {

        System.out.println("========================================");
        System.out.println("       ===== PENDING ORDERS =====");
        System.out.println("========================================");

        // This variable remembers if we found at least one pending order.
        boolean foundPending = false;

        for (Order order : orders) {
            // equals() compares text. We use it instead of ==.
            if (order.getOrderStatus().equals("Pending")) {
                order.displayOrderDetails();
                order.displayOrderStatus();
                System.out.println();
                foundPending = true;
            }
        }

        // If no pending order was found, tell the staff.
        if (!foundPending) {
            System.out.println("There are no pending orders.");
            System.out.println();
        }
    }

    // FLOW (Staff Menu [2], also used by [4])
    // Displays every order, no matter what the status is.
    public void displayAllOrders(ArrayList<Order> orders) {
        System.out.println("========================================");
        System.out.println("       ===== ALL ORDERS =====");
        System.out.println("========================================");

        if (orders.isEmpty()) {
            System.out.println("There are no orders yet.");
            System.out.println();
            return; // Stop the method here.
        }

        for (Order order : orders) {
            order.displayOrderDetails();
            order.displayOrderStatus();
            System.out.println();
        }
    }

    // FLOW (Staff Menu [4]): show orders -> enter Order ID ->
    // move that order to its next status.
    // Moves one selected order to the next status.
    // Sequence: Pending -> Preparing -> Ready -> Completed
    // The Scanner is created in Main and given to this method.
    public void updateOrderStatus(ArrayList<Order> orders, Scanner sc) {

        if (orders.isEmpty()) {
            System.out.println("There are no orders to update.");
            return;
        }

        // Show the orders first so the staff can see the Order IDs.
        displayAllOrders(orders);

        int orderId = 0;
        Order selectedOrder = null;

        while (selectedOrder == null) {

            System.out.print("Enter the Order ID to update (0 to cancel): ");
            String text = sc.nextLine();

            // try-catch stops the program from crashing if the staff types letters.
            try {
                orderId = Integer.parseInt(text.trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            if (orderId == 0) {
                System.out.println("Order status update cancelled.");
                return;
            }

            if (orderId < 0) {
                System.out.println("Invalid Order ID. Please try again.");
                continue;
            }

            for (Order order : orders) {
                if (order.getOrderId() == orderId) {
                    selectedOrder = order;
                    break;
                }
            }

            if (selectedOrder == null) {
                System.out.println("Order not found. Please try again.");
            }
        }

        // Find the next status from the current status.
        String currentStatus = selectedOrder.getOrderStatus();
        String nextStatus;

        if (currentStatus.equals("Pending")) {
            nextStatus = "Preparing";
        } else if (currentStatus.equals("Preparing")) {
            nextStatus = "Ready";
        } else if (currentStatus.equals("Ready")) {
            nextStatus = "Completed";
        } else {
            System.out.println("This order is already Completed.");
            return;
        }

        // setOrderStatus() returns true if the change worked.
        if (selectedOrder.setOrderStatus(nextStatus)) {
            System.out.println("Order " + orderId + " is now " + nextStatus + ".");
        } else {
            System.out.println("The status could not be changed.");
        }
    }

    // FLOW (Staff Menu [3], step 1): shows available and storage stock.
    // Displays each food name and its available stock.
    // The number before each food is used when staff selects a food.
    public void displayFoodStock(ArrayList<FoodItem> foodItems) {
        System.out.println("========================================");
        System.out.println("     ===== MANAGE FOOD STOCK =====");
        System.out.println("========================================");

        for (int i = 0; i < foodItems.size(); i++) {
            FoodItem item = foodItems.get(i);
            // i starts at 0, so we show i + 1 to start the list at 1.
            System.out.println((i + 1) + ". " + item.getFoodName() + " - Available: " + item.getStock() + " | Storage: "
                    + item.getStorageStock());
        }
    }

    // FLOW (Staff Menu [3]): choose food -> enter quantity ->
    // confirm -> transfer from storage to available stock.
    // Lets staff choose a food item and add stock to it.
    // Only quantities from 1 to 100 are accepted.
    public void manageFoodStock(ArrayList<FoodItem> foodItems, Scanner sc) {

        if (foodItems.isEmpty()) {
            System.out.println("There are no food items available.");
            return;
        }

        displayFoodStock(foodItems);

        int foodNumber;

        while (true) {
            System.out.println("========================================");
            System.out.println("Select a food item to add stock.");
            System.out.print("Select a food number (0 to cancel): ");
            String foodText = sc.nextLine();

            if (!foodText.trim().matches("0|[1-9][0-9]*")) {
                System.out.println("Invalid input. Please enter a valid food number.");
                continue;
            }

            try {
                foodNumber = Integer.parseInt(foodText.trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Food number is too large.");
                continue;
            }

            if (foodNumber == 0) {
                System.out.println("Stock management cancelled.");
                return;
            }

            // The number must be inside the list size.
            if (foodNumber < 1 || foodNumber > foodItems.size()) {
                System.out.println("Food number not found. Please try again.");
                continue;
            }

            break;

        }
        // Lists start at index 0, so we subtract 1.
        // This is the SAME FoodItem object that customers see.
        FoodItem selectedFood = foodItems.get(foodNumber - 1);
        System.out.println("");
        System.out.println("Selected food: " + selectedFood.getFoodName());
        System.out.println(
                "Available stock: " + selectedFood.getStock() + " | Storage stock: " + selectedFood.getStorageStock());

        System.out.println("");

        if (selectedFood.getStorageStock() == 0) {
            System.out.println(
                    "Sorry, there are no more " + selectedFood.getFoodName() + " items available in the storage.");
            return;
        }

        int quantity;

        while (true) {
            System.out.print("Enter quantity to add (1-100, 0 to cancel): ");
            String quantityText = sc.nextLine();

            if (!quantityText.trim().matches("0|[1-9][0-9]*")) {
                System.out.println("Invalid input. Quantity must be a whole number and must be without leading zeros.");
                continue;
            }

            try {
                quantity = Integer.parseInt(quantityText.trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Quantity is too large.");
                continue;
            }

            if (quantity == 0) {
                System.out.println("Stock update cancelled.");
                return;
            }

            // Check the allowed range.
            if (quantity < 1 || quantity > 100) {
                System.out.println("Quantity must be from 1 to 100.");
                continue;
            }

            if (quantity > selectedFood.getStorageStock()) {
                System.out.println("Sorry, there is not enough stock in storage. Available storage stock: "
                        + selectedFood.getStorageStock());
                continue;
            }

            break;

        }

        while (true) {
            System.out.print("Are you sure you want to transfer " + quantity
                    + " items from storage to available stock for "
                    + selectedFood.getFoodName() + "? (Yes/No): ");

            String confirmation = sc.nextLine().trim();

            if (confirmation.equalsIgnoreCase("Yes")) {
                break;
            } else if (confirmation.equalsIgnoreCase("No")) {
                System.out.println("Stock update cancelled.");
                return;
            } else {
                System.out.println("Invalid input. Please enter Yes or No.");
            }
        }

        // Transfers the requested quantity from storage to available stock.
        if (selectedFood.addStock(quantity)) {
            System.out.println("Transferred " + quantity + " to " + selectedFood.getFoodName()
                    + ". New available stock: "
                    + selectedFood.getStock() + " | Remaining storage stock: " + selectedFood.getStorageStock());
        } else {
            System.out.println("Stock could not be added.");
        }
    }
}
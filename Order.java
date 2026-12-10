import java.util.ArrayList;

// CLASS: Order
// SYSTEM FLOW: Created in Main only after the customer confirms the cart.
// It is saved in the shared orders list, so both Customer and Staff
// see the same order and the same status.
// Status flow: Pending -> Preparing -> Ready -> Completed
public class Order {

    // Instance fields used to store the information of each order.
    private int orderId; // Unique number assigned for each order
    private Customer customer; // Customer who placed the order.
    private ArrayList<FoodItem> orderedItems; // List of food items included in the order.
    private ArrayList<Integer> orderedQuantities; // Quantity of each food item (NOTE: Must be same index as
    // orderedItems).
    private double totalAmount; // Total price of the order.
    private String orderStatus; // Current status of the order. Ex. values: "Pending", "Preparing", "Ready", and
    // "Completed".

    // FLOW: A new order copies the cart items, so clearing the cart
    // afterwards does not erase the order. Its status starts as "Pending".
    // Constructor
    // Sets the details of a newly created order.
    public Order(int orderId, Customer customer, ArrayList<FoodItem> items,
                 ArrayList<Integer> quantities, double totalAmount) {
        this.orderId = orderId;
        this.customer = customer;

        // Make COPIES of the lists.
        // If the customer's cart is cleared later, the order keeps its items.
        orderedItems = new ArrayList<>(items);
        orderedQuantities = new ArrayList<>(quantities);

        this.totalAmount = totalAmount;

        // Sets the starting status of every new order.
        orderStatus = "Pending";
    }

    // Getter methods

    // Returns the order ID.
    public int getOrderId() {
        return orderId;
    }

    // Returns the customer object who placed the order.
    public Customer getCustomer() {
        return customer;
    }

    // Returns the Customer ID of the customer who placed the order.
    public int getCustomerId() {
        return customer.getCustomerId();
    }

    // Returns a copy of the list of ordered food items.
    public ArrayList<FoodItem> getOrderedItems() {
        return new ArrayList<>(orderedItems);
    }

    // Returns a copy of the quantities of each ordered food items.
    public ArrayList<Integer> getOrderedQuantities() {
        return new ArrayList<>(orderedQuantities);
    }

    // Returns the total amount of the order.
    public double getTotalAmount() {
        return totalAmount;
    }

    // Returns the current status of the order.
    public String getOrderStatus() {
        return orderStatus;
    }

    // FLOW: Prints the receipt for the customer and the order list for Staff.
    // Displays all the information about the order.
    public void displayOrderDetails() {
        System.out.println("       ===== ORDER DETAILS =====");
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer Name: " + customer.getUserName());
        System.out.println("-------------------------");

        // The same index i is used for both lists
        // For loop that goes through the ordered items and gets their matching
        // quantities.
        for (int i = 0; i < orderedItems.size(); i++) {
            FoodItem item = orderedItems.get(i);
            int quantity = orderedQuantities.get(i);
            double subtotal = item.getPrice() * quantity;

            System.out.println(item.getFoodName() + " - PHP" + item.getPrice()
                    + " x " + quantity + " = PHP" + subtotal);
        }

        System.out.println("-------------------------");
        System.out.println("Total Amount: PHP" + totalAmount);
    }

    // These METHODS below are responsible for changing the order's status.

    // FLOW (Staff > Update Order Status): moves the order one step forward.
    // Updates the order's status if it is valid. For example, if current order
    // status is "Pending", and the requested new status is "Preparing", the new
    // order status is "Preparing" because it is valid.
    // If both conditions are true, it changes the status to the requested new
    // status, if none of conditions are true, this means that the requested status
    // change is now allowed.
    // Correct sequence: Pending -> Preparing -> Ready -> Completed
    public boolean setOrderStatus(String newStatus) {
        if (orderStatus.equals("Pending") && "Preparing".equalsIgnoreCase(newStatus)) {
            orderStatus = "Preparing";
            return true;
        }

        if (orderStatus.equals("Preparing") && "Ready".equalsIgnoreCase(newStatus)) {
            orderStatus = "Ready";
            return true;
        }

        if (orderStatus.equals("Ready") && "Completed".equalsIgnoreCase(newStatus)) {
            orderStatus = "Completed";
            return true;
        }

        // Does not allow the order to skip status, go back, or use an unknown word.
        return false;
    }

    // FLOW: Used on the receipt, in Check Order Status, and in the Staff order lists.
    // Displays the current status of the order
    public void displayOrderStatus() {
        System.out.println("Order Status: " + orderStatus);
    }
}
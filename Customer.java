import java.util.ArrayList;

// CLASS: Customer (inherits from User)
// SYSTEM FLOW: Created in Main after a person enters their name.
// Process: view food menu -> choose food -> enter quantity ->
// add to cart -> confirm order.
// The cart uses two lists with matching indexes:
// foodCart.get(i) has the quantity foodQuantities.get(i).
public class Customer extends User {

    private ArrayList<FoodItem> foodCart;
    private ArrayList<Integer> foodQuantities;
    private int customerId;

    public Customer(int customerId, String userName) {
        super(userName);
        this.customerId = customerId;
        foodCart = new ArrayList<>();
        foodQuantities = new ArrayList<>();

    }

    // FLOW: Shown repeatedly until the customer chooses [6].
    // Displays customer menu
    @Override
    public void displayMenu() {
        System.out.println("========================================");
        System.out.println("       ===== CUSTOMER MENU =====");
        System.out.println("========================================");
        System.out.println("[1] View Food Menu");
        System.out.println("[2] View Cart");
        System.out.println("[3] Remove Item from Cart");
        System.out.println("[4] Clear Cart");
        System.out.println("[5] Check Order Status");
        System.out.println("[6] Return to Main Menu");
    }

    // ID
    public int getCustomerId() {
        return customerId;
    }

    // FLOW: Shows the stock this customer can still order
    // (item stock minus the quantity already in the cart).
    public int getAvailableStock(FoodItem item) {
        int totalQuantity = 0;

        for (int i = 0; i < foodCart.size(); i++) {
            if (foodCart.get(i).getFoodId() == item.getFoodId()) {
                totalQuantity += foodQuantities.get(i);
            }
        }
        return item.getStock() - totalQuantity;
    }

    // FLOW (Menu [1], step 1): lists food grouped by category with continuous numbers.
    public void displayFoodMenu(ArrayList<FoodItem> foodItems) {

        // foodNumber is for display purpose.
        // To make it easy for customer to choose a dish.
        int foodNumber = 1;
        System.out.println("========================================");
        System.out.println("       ===== FOOD MENU =====");
        System.out.println("========================================");
        System.out.println();
        System.out.println("       ----- MAIN DISH -----");

        // Using enhanced for loop
        // Displays main dishes and its information
        for (FoodItem item : foodItems) {

            if (item.getCategory().equalsIgnoreCase("Main Dish")) {
                System.out.println(foodNumber + ". " + item.getFoodName() + " - PHP" + item.getPrice() + " - Stock: "
                        + getAvailableStock(item));
                foodNumber++;
            }
        }

        System.out.println("\n        ----- DRINKS -----");

        // Using enhanced for loop
        // Displays drinks and its information
        for (FoodItem item : foodItems) {

            if (item.getCategory().equalsIgnoreCase("Drinks")) {
                System.out.println(foodNumber + ". " + item.getFoodName() + " - PHP" + item.getPrice() + " - Stock: "
                        + getAvailableStock(item));
                foodNumber++;
            }
        }

        System.out.println("\n         ----- SOUP -----");

        // Using enhanced for loop
        // Displays soups and its information
        for (FoodItem item : foodItems) {

            if (item.getCategory().equalsIgnoreCase("Soup")) {
                System.out.println(foodNumber + ". " + item.getFoodName() + " - PHP" + item.getPrice() + " - Stock: "
                        + getAvailableStock(item));
                foodNumber++;
            }
        }

    }

    // FLOW (Menu [1], step 2): turns the number typed by the customer into a FoodItem.
    // It counts in the same order as displayFoodMenu().
    public FoodItem getFoodByNumber(ArrayList<FoodItem> foodItems, int numberSelected) {

        int foodNumber = 1;

        // The enhanced for loop block is used to check every food in the list.
        for (FoodItem item : foodItems) {

            // The if block is used to check if the current food item belongs to the Main
            // Dish.
            if (item.getCategory().equalsIgnoreCase("Main Dish")) {
                // Checks if the food/menu number matches the customer's selected number.
                if (foodNumber == numberSelected) {
                    // If it matches, returns the selected food item.
                    return item;
                }

                // Increases the menu number by 1
                foodNumber++;
            }
        }
        // The enhanced for loop block is used to check every food in the list.
        for (FoodItem item : foodItems) {
            // The if block is used to check if the current food item belongs to the Drinks.
            if (item.getCategory().equalsIgnoreCase("Drinks")) {
                // Checks if the food/menu number matches the customer's selected number.
                if (foodNumber == numberSelected) {
                    // If it matches, returns the selected food item.
                    return item;
                }
                // Increases the menu number by 1
                foodNumber++;
            }
        }
        // The enhanced for loop block is used to check every food in the list.
        for (FoodItem item : foodItems) {
            // The if block is used to check if the current food item belongs to the Soup.
            if (item.getCategory().equalsIgnoreCase("Soup")) {
                // Checks if the food/menu number matches the customer's selected number.
                if (foodNumber == numberSelected) {
                    // If it matches, returns the selected food item.
                    return item;
                }
                // Increases the menu number by 1
                foodNumber++;
            }
        }

        // It returns null if the number entered do not match with food items.
        // For example, if the customer enters 10, but the menu has only 9 item, the
        // method will return null.
        return null;

    }

    // FLOW (Menu [1], step 3): checks cart quantity + new quantity against the stock.
    // The checkFoodStock() method is used to check if item has enough stock.
    public boolean checkFoodStock(FoodItem item, int quantity) {
        int totalQuantity = 0;

        for (int i = 0; i < foodCart.size(); i++) {
            if (foodCart.get(i).getFoodId() == item.getFoodId()) {
                totalQuantity += foodQuantities.get(i);
            }
        }

        if (item.hasEnoughStock(totalQuantity + quantity)) {

            // return true if the requested quantity is available.
            return true;
        }
        // return false if the requested quantity is not available.
        return false;
    }

    // FLOW (Menu [1], step 3): rejects zero or negative quantities.
    // Checks if the entered quantity is valid.
    public boolean isValidQuantity(int quantity) {
        // Checks if the entered quantity is greater than zero.
        // This method is used to avoid customers zero or negative numbers.
        if (quantity > 0) {
            return true;
        }

        return false;
    }

    // FLOW (Menu [1], step 4): saves the choice in the cart. Stock is not deducted yet.
    // Used to add a food item and its quantity to a cart.
    public void addToCart(FoodItem item, int quantity) {
        foodCart.add(item);
        foodQuantities.add(quantity);
    }

    // FLOW: Used by the cart summary and when the order is confirmed.
    // Calculates the total of all food items inside the food cart.
    public double calculateTotal() {

        // Starts at 0 because the cart has no food item to calculate.
        double total = 0;

        // The for loop is used to check every food inside the cart.
        for (int i = 0; i < foodCart.size(); i++) {

            // Gets the food item inside the cart then stores it on variable named 'item'.
            // It also gets its matching quantity.
            FoodItem item = foodCart.get(i);
            int quantity = foodQuantities.get(i);

            // Multiplies the food price by its quantities.
            total += item.getPrice() * quantity;
        }

        // Returns the calculated total.
        return total;
    }

    // FLOW: Shown before order confirmation and in Menu [2] View Cart.
    public void displayCartSummary() {
        System.out.println("========================================");
        System.out.println("   ===== CUSTOMER ORDER SUMMARY =====");

        // The for loop is used to check every food inside the cart.
        for (int i = 0; i < foodCart.size(); i++) {
            // Gets the item and its quantity inside the cart then stores it on variable
            // named 'item' and 'quantity'.
            FoodItem item = foodCart.get(i);
            int quantity = foodQuantities.get(i);

            // Calculates the total of the current food item.
            double total = item.getPrice() * quantity;

            // Displays the food item information.
            System.out.println(item.getFoodName() + " - PHP" + item.getPrice() + " x " + quantity + " = PHP" + total);

        }

        System.out.println("========================================");
        System.out.println("Total Amount: PHP" + calculateTotal());
    }

    // FLOW (Menu [3]): numbers the cart items so one can be selected.
    public void displayCartForRemoval() {
        System.out.println("          ===== YOUR CART =====");

        for (int i = 0; i < foodCart.size(); i++) {
            FoodItem item = foodCart.get(i);
            int quantity = foodQuantities.get(i);

            System.out.println((i + 1) + ". "
                    + item.getFoodName() + " - PHP"
                    + item.getPrice() + " x " + quantity);
        }
    }

    // FLOW: Returns copies, so other classes cannot change the real cart lists.
    public ArrayList<FoodItem> getFoodCart() {
        return new ArrayList<>(foodCart);
    }

    public ArrayList<Integer> getFoodQuantities() {
        return new ArrayList<>(foodQuantities);
    }

    // FLOW: Runs after an order is confirmed or cancelled, and in Menu [4].
    // Method used to remove all the food items and their quantities inside the
    // cart.
    // It is used when an order is completed or cancelled.
    public void clearFoodCart() {
        foodCart.clear();
        foodQuantities.clear();
    }

    // FLOW (Menu [3]): removes the item and its quantity at the same index.
    public boolean removeFromCart(int cartNumber) {
        if (cartNumber < 1 || cartNumber > foodCart.size()) {
            return false;
        }

        int index = cartNumber - 1;

        foodCart.remove(index);
        foodQuantities.remove(index);

        return true;
    }

}
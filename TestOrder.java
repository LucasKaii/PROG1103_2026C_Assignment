import java.util.Scanner;

public class TestOrder {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

		// Prepare a menu of optional add-ons available at the store (standard array)
        Ingredient[] extraMenu = new Ingredient[8];
        extraMenu[0] = new Ingredient("Lettuce", 0.80, 10, "Vegetable", false);
        extraMenu[1] = new Ingredient("Pickles", 0.60, 10, "Vegetable", false);
        extraMenu[2] = new Ingredient("Tomatoes", 0.80, 15, "Vegetable", false);
        extraMenu[3] = new Ingredient("Onions", 0.50, 15, "Vegetable", false);
        extraMenu[4] = new Ingredient("Cheese", 1.50, 80, "Cheese", false);
        extraMenu[5] = new Ingredient("Ketchup", 0.50, 20, "Sauce", false);
        extraMenu[6] = new Ingredient("Mayonnaise", 0.70, 90, "Sauce", false);
        extraMenu[7] = new Ingredient("Champignon", 1.80, 35, "Vegetable", false);
		
		// Use two standard arrays to store the entire order.
		Burger[] orderBurgers = new Burger[10];
        int[] orderQuantities = new int[10];
        int orderCount = 0;

        boolean ordering = true;

		while (ordering) {
            // Select a burger
            System.out.println("\n=== Select a Burger ===");
            System.out.println("1. Beef Burger");
            System.out.println("2. Chicken Burger");
            System.out.println("3. Fish Burger");
            System.out.print("Enter choice (1-3): ");
            int burgerChoice = input.nextInt();

            Burger currentBurger;
            if (burgerChoice == 1) {
                currentBurger = BurgerMenu.createBurger("Beef Burger");
            } else if (burgerChoice == 2) {
                currentBurger = BurgerMenu.createBurger("Chicken Burger");
            } else if (burgerChoice == 3) {
                currentBurger = BurgerMenu.createBurger("Fish Burger");
            } else {
                System.out.println("Invalid choice! Please enter 1, 2, or 3.");
                continue; // Repick or Make a new choice
            }

            // Customizable ingredient cycle (add or remove manually)
            boolean customizing = true;
            while (customizing) {
                System.out.println("\n--- Current Burger Details ---");
                System.out.println(currentBurger.getBurgerInfo());

                System.out.println("\nWhat would you like to do?");
                System.out.println("1. Add an extra ingredient");
                System.out.println("2. Remove an ingredient");
                System.out.println("3. Confirm burger & enter quantity");
                System.out.print("Enter option (1-3): ");
                int action = input.nextInt();

				if (action == 1) {
                    System.out.println("\nAvailable Extra Ingredients (Max 1 each):");
                    
                    for (int i = 0; i < extraMenu.length; i++) {
                        System.out.println((i + 1) + ". " + extraMenu[i].getInfo());
                    }
                    
                    System.out.print("Select ingredient number to add (1-" + extraMenu.length + "): ");
                    int addIdx = input.nextInt() - 1;

                    if (addIdx >= 0 && addIdx < extraMenu.length) {
                        System.out.println(">> " + currentBurger.addIngredient(extraMenu[addIdx]));
                    } else {
                        System.out.println(">> Invalid ingredient number!");
                    }

                } else if (action == 2) {
                    // display first the ingredient options for the current burger
                    System.out.println("\nCurrent Ingredients in Your Burger:");
                    System.out.print(currentBurger.getCurrentIngredientsList());

                    System.out.print("Type the ingredient name to remove (case-insensitive): ");
                    input.nextLine(); 
                    String removeName = input.nextLine();

                    // Find the corresponding Ingredient object within the current burger (case-insensitive)
                    Ingredient target = currentBurger.findIngredientByName(removeName);
                    System.out.println(">> " + currentBurger.removeIngredient(target));

                } else if (action == 3) {
                    customizing = false;
                } else {
                    System.out.println(">> Invalid option!");
                }
            }

            // Enter the quantity for this type of burger (1 to 5)
            int quantity = 0;
            while (quantity < 1 || quantity > 5) {
                System.out.print("Enter quantity for this burger (1 - 5): ");
                quantity = input.nextInt();
                if (quantity < 1 || quantity > 5) {
                    System.out.println(">> Invalid quantity! Must be between 1 and 5.");
                }
            }

            // Store in the order array
            orderBurgers[orderCount] = currentBurger;
            orderQuantities[orderCount] = quantity;
            orderCount++;
            System.out.println(">> Added to order!");

            // Ask whether to continue adding items, view the total order, or clear the order
            boolean askingNext = true;
            while (askingNext) {
                System.out.println("\n1. Add another burger");
                System.out.println("2. View Order Summary & Finish");
                System.out.println("3. Clear Order & Restart");
                System.out.print("Enter choice (1-3): ");
                int nextStep = input.nextInt();

                if (nextStep == 1) {
                    askingNext = false;
                } else if (nextStep == 2) {
                    askingNext = false;
                    ordering = false;
                } else if (nextStep == 3) {
                    System.out.print("Are you sure you want to clear the order? (yes/no): ");
                    String confirm = input.next();
                    if (confirm.equalsIgnoreCase("yes")) {
                        orderCount = 0;
                        askingNext = false;
                        System.out.println(">> Order has been cleared! Starting over...");
                    } else if (confirm.equalsIgnoreCase("no")) {
                        System.out.println(">> Clear cancelled. Your order is still kept.");
                    } else {
                        System.out.println(">> Invalid input! Please type yes or no.");
                    }
                } else {
                    System.out.println(">> Invalid choice!");
                }
            }
        }
        
        
        	// Display the final total order summary
        	System.out.println("\n================ ORDER SUMMARY ================");
        	double grandTotalPrice = 0;
        	int grandTotalCalories = 0;

	        for (int i = 0; i < orderCount; i++) {
	            double itemTotal = orderBurgers[i].calculatePrice() * orderQuantities[i];
	            int itemCalories = orderBurgers[i].calculateCalories() * orderQuantities[i];
	
	            grandTotalPrice = grandTotalPrice + itemTotal;
	            grandTotalCalories = grandTotalCalories + itemCalories;
	
	            System.out.println("Item #" + (i + 1) + " (Qty: " + orderQuantities[i] + ")");
	            System.out.println(orderBurgers[i].getBurgerInfo());
	            System.out.println("Subtotal: RM " + (Math.round(itemTotal * 100.0) / 100.0)
	                    + " | " + itemCalories + " kcal");
	            System.out.println("-----------------------------------------------");
	        }
	
	        System.out.println("TOTAL PRICE: RM " + String.format("%.2f", grandTotalPrice));
        System.out.println("TOTAL CALORIES: " + grandTotalCalories + " kcal");
        System.out.println("===============================================");
	
	        input.close();
    }
}
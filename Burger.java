public class Burger {
    // private attribute (encapsulation)
    private String burgerName;
    private Ingredient[] ingredients; // Store ingredients using a standard array
    private int count;                // Record the number of ingredients currently present.

    // Constructor: Assign a name and prepare an array holding up to 15 ingredients.
    public Burger(String burgerName) {
        this.burgerName = burgerName;
        this.ingredients = new Ingredient[15];
        this.count = 0;
    }

    public String getBurgerName() {
        return burgerName;
    }

	// Find the Ingredient in the current burger by name (case-insensitive)
	public Ingredient findIngredientByName(String name) {
        for (int i = 0; i < count; i++) {
            if (ingredients[i].getName().equalsIgnoreCase(name.trim())) {
                return ingredients[i];
            }
        }
        return null;
    }
	
    // Check whether ingredient is already present in the burger (case-insensitive)
    public boolean hasIngredient(Ingredient item) {
    	if (item == null) return false;
        for (int i = 0; i < count; i++) {
            if (ingredients[i].equals(item)) {
                return true;  // if found same ingredient
            }
        }
        return false; // if doesnt found same ingredient
    }

    // Add ingredient
    public String addIngredient(Ingredient item) {
        if (hasIngredient(item)) {
            return "Cannot add: " + item.getName() + " is already in the burger!";
        }
        if (count >= ingredients.length) {
            return "Cannot add: Maximum ingredients reached!";
        }
        ingredients[count] = item;
        count++;
        return "Added: " + item.getName();
    }

	// Remove ingredient 
    public String removeIngredient(Ingredient item) {
    	
    	if (item == null) {
            return "Cannot remove: Ingredient not found in the burger!";
        }
    	
		// check first if it is a mandatory ingredient (bread or patty)
        if (item.isRequired()) {
            return "Cannot remove: " + item.getName() + " is required!";
        }

        // Find its position in the array
        for (int i = 0; i < count; i++) {
            if (ingredients[i].getName().equalsIgnoreCase(item.getName())) {
				// Found it and shift the subsequent ingredients one space forward to fill the gap.
                for (int j = i; j < count - 1; j++) {
                    ingredients[j] = ingredients[j + 1];
                }
                ingredients[count - 1] = null; // empty last space of array
                count--;
                return "Removed: " + item.getName();
            }
        }
        return "Cannot remove: " + item.getName() + " is not in the burger!";
    }

	// // Returns the current ingredient list text
	public String getCurrentIngredientsList() {
        String list = "";
        for (int i = 0; i < count; i++) {
            list = list + (i + 1) + ". " + ingredients[i].getInfo() + "\n";
        }
        return list;
    }


    // Calculate the total price for one burger
    public double calculatePrice() {
        double total = 0;
        for (int i = 0; i < count; i++) {
            total = total + ingredients[i].getPrice();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    // Calculate the total calories for one burger
    public int calculateCalories() {
        int total = 0;
        for (int i = 0; i < count; i++) {
            total = total + ingredients[i].getCalories();
        }
        return total;
    }

    // Return the full information for the burger
	public String getBurgerInfo() {
	    StringBuilder info = new StringBuilder();
	    info.append("Burger: ").append(burgerName).append("\nIngredients:\n");
	    for (int i = 0; i < count; i++) {
	        info.append(" - ").append(ingredients[i].getInfo()).append("\n");
	    }
	    info.append("Unit Price: RM ").append(String.format("%.2f", calculatePrice())).append("\n");
	    info.append("Unit Calories: ").append(calculateCalories()).append(" kcal");
	    return info.toString();
	}
}
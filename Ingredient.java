/*
A burger order station
- allows a customer to select a burger ( using a single-window JavaFX application )
- allows a customer to customise (add or remove) ingredients 
- allows a customer enter a quantity, and view the calculated order summary.

I. Burger Selection
- Allow the customer to select a Beef Burger, Chicken Burger, or Fish Burger.
- Create the selected burger with its standard ingredients.
- Each burger must contain a required bun and patty that cannot be removed.
II. Ingredient Management
- Display the ingredients currently included in the selected burger.
- Allow available ingredients to be added to the burger.
- Allow removable ingredients to be removed from the burger.
- Prevent the same ingredient from being added more than once.
III. Order Calculation
- Allow the customer to enter a quantity from 1 to 5.
- Calculate the price and calories from the ingredients currently contained in the burger.
- Display the burger details, quantity, total price, and total calories.
- Allow the customer to clear the current order.
- Display suitable feedback for invalid input or operations.
*/

//Define and save all information for an ingredient.

public class Ingredient {
	// encapsulation, prevent external changes (e.g.: beef.price = 0;) 
	private String name;
	private double price;
    private int calories;
    private String category;
    private boolean required;
    
    public Ingredient(String name, double price, int calories, String category, boolean required) {
        this.name = name;
        this.price = price;
        this.calories = calories;
        this.category = category;
        this.required = required;
    }
    
    // using getter method and not " beef.price; "
    // allowing view it, but not permitted to make any changes.
    
    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getCalories() {
        return calories;
    }

    public String getCategory() {
        return category;
    }

    public boolean isRequired() {
        return required;
    }

	// return ingredient using string description
	public String getInfo() {
        String priceText = String.format("%.2f", price);
        if (required) {
            return name + " (Required) - RM " + priceText + " | " + calories + " kcal";
        } else {
            return name + " - RM " + priceText + " | " + calories + " kcal";
        }
    }
    
    @Override
	public boolean equals(Object obj) {
	    if (this == obj) return true;
	    if (obj == null || getClass() != obj.getClass()) return false;
	    Ingredient that = (Ingredient) obj;
	    return this.name.equalsIgnoreCase(that.name);
	}
	
	@Override
	public int hashCode() {
	    return name.toLowerCase().hashCode();
	}
    
}
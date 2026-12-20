public class BurgerMenu {

	// static method and the return type is Burger
    public static Burger createBurger(String burgerType) {
        Burger burger = new Burger(burgerType);

        // Required ingredient: Bun (set `required = true`); cannot be removed.
        Ingredient bun = new Ingredient("Burger Bun", 1.50, 140, "Bun", true);

        if (burgerType.equals("Beef Burger")) {
            Ingredient beefPatty = new Ingredient("Beef Patty", 6.00, 280, "Patty", true);
            Ingredient lettuce = new Ingredient("Lettuce", 0.80, 10, "Vegetable", false);
            Ingredient tomato = new Ingredient("Tomatoes", 0.80, 15, "Vegetable", false);

            burger.addIngredient(bun);
            burger.addIngredient(beefPatty);
            burger.addIngredient(lettuce);
            burger.addIngredient(tomato);
        } else if (burgerType.equals("Chicken Burger")) {
            Ingredient chickenPatty = new Ingredient("Chicken Patty", 5.50, 230, "Patty", true);
            Ingredient lettuce = new Ingredient("Lettuce", 0.80, 10, "Vegetable", false);
            Ingredient mayo = new Ingredient("Mayonnaise", 0.70, 90, "Sauce", false);

            burger.addIngredient(bun);
            burger.addIngredient(chickenPatty);
            burger.addIngredient(lettuce);
            burger.addIngredient(mayo);
        } else if (burgerType.equals("Fish Burger")) {
            Ingredient fishPatty = new Ingredient("Fish Fillet", 5.80, 210, "Patty", true);
            Ingredient tartarSauce = new Ingredient("Tartar Sauce", 0.80, 85, "Sauce", false);

            burger.addIngredient(bun);
            burger.addIngredient(fishPatty);
            burger.addIngredient(tartarSauce);
        }

        return burger;
    }
}
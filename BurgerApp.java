/*

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class BurgerApp extends Application {

    @Override
    public void start(Stage stage) {
        // Create the top title
        Label titleLabel = new Label("=== Burger Order Station ===");

        // Create a vertical container (VBox) for the central area (with a spacing of 10 pixels)
        VBox centerBox = new VBox(10);
        centerBox.setPadding(new Insets(15));
        Label infoLabel = new Label("Welcome! Select your burger to start.");
        Button testButton = new Button("Beef Burger");
        centerBox.getChildren().addAll(infoLabel, testButton);

        // Use BorderPane for the overall layout
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(15));
        root.setTop(titleLabel);
        root.setCenter(centerBox);

        // Place the layout into a Scene (width 600, height 450) and attach it to the Stage window for display
        Scene scene = new Scene(root, 600, 450);
        stage.setTitle("PROG1114 - Burger Order Station");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

*/



import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class BurgerApp extends Application {

    // The burger object currently being ordered
    private Burger currentBurger;

    // Array for the entire order (hold up to 10 burgers)
    private Burger[] orderBurgers = new Burger[10];
    private int[] orderQuantities = new int[10];
    private int orderCount = 0;

    // Confirm whether "Confirm Clear Order" action is to-do (true -> "Clear" and await click on "Confirm Clear")
    private boolean waitingClearConfirm = false;

    // Optional Toppings Menu
    private Ingredient[] extraMenu = new Ingredient[8];

    @Override
    public void start(Stage stage) {
        // Initialize optional ingredients
        extraMenu[0] = new Ingredient("Lettuce", 0.80, 10, "Vegetable", false);
        extraMenu[1] = new Ingredient("Pickles", 0.60, 10, "Vegetable", false);
        extraMenu[2] = new Ingredient("Tomatoes", 0.80, 15, "Vegetable", false);
        extraMenu[3] = new Ingredient("Onions", 0.50, 15, "Vegetable", false);
        extraMenu[4] = new Ingredient("Cheese", 1.50, 80, "Cheese", false);
        extraMenu[5] = new Ingredient("Ketchup", 0.50, 20, "Sauce", false);
        extraMenu[6] = new Ingredient("Mayonnaise", 0.70, 90, "Sauce", false);
        extraMenu[7] = new Ingredient("Champignon", 1.80, 35, "Vegetable", false);

        // By default, create a Beef Burger first
        currentBurger = BurgerMenu.createBurger("Beef Burger");

        // --- 1. Top Section: Title + Hamburger Menu Button ---
        Label titleLabel = new Label("=== Burger Order Station ===\nPlease select the burger flavor: ");
        Button btnBeef = new Button("Beef Burger");
        Button btnChicken = new Button("Chicken Burger");
        Button btnFish = new Button("Fish Burger");

        HBox burgerSelectBox = new HBox(10, btnBeef, btnChicken, btnFish);
        VBox topBox = new VBox(8, titleLabel, burgerSelectBox);
        topBox.setPadding(new Insets(10));

        // --- 2. Left side: List of buttons for adding ingredients ---
        Label addTitle = new Label("Add Extra Ingredient:");
        VBox addBox = new VBox(6, addTitle);
        addBox.setPadding(new Insets(10));

        Button[] addButtons = new Button[extraMenu.length];
        for (int i = 0; i < extraMenu.length; i++) {
            addButtons[i] = new Button(extraMenu[i].getName() + " (+RM " + String.format("%.2f", extraMenu[i].getPrice()) + ")");
            addBox.getChildren().add(addButtons[i]);
        }

        // --- 3. Middle: Current burger details + remove ingredients + quantity and action buttons ---
        Label burgerDetailTitle = new Label("Current Burger Details:");
        TextArea burgerDetailArea = new TextArea();
        burgerDetailArea.setEditable(false);
        burgerDetailArea.setPrefRowCount(10);
        burgerDetailArea.setText(currentBurger.getBurgerInfo());

        Label removeLabel = new Label("Remove Ingredient:");
        TextField removeField = new TextField();
        removeField.setPromptText("e.g. Cheese or lettuce");
        Button btnRemove = new Button("Remove");

        Label qtyLabel = new Label("Quantity (1 - 5):");
        TextField qtyField = new TextField();
        qtyField.setPromptText("1 to 5");
        Button btnAddOrder = new Button("Add to Order");
        Button btnClear = new Button("Clear Order");

        GridPane controlGrid = new GridPane();
        controlGrid.setHgap(8);
        controlGrid.setVgap(8);
        controlGrid.add(removeLabel, 0, 0);
        controlGrid.add(removeField, 1, 0);
        controlGrid.add(btnRemove, 2, 0);

        controlGrid.add(qtyLabel, 0, 1);
        controlGrid.add(qtyField, 1, 1);
        controlGrid.add(btnAddOrder, 2, 1);
        controlGrid.add(btnClear, 3, 1);

        VBox centerBox = new VBox(10, burgerDetailTitle, burgerDetailArea, controlGrid);
        centerBox.setPadding(new Insets(10));

        // --- 4. Bottom: Notification/Prompt + Order Summary ---
        Label feedbackLabel = new Label("Ready. Select a burger or customize ingredients.");
        Label summaryTitle = new Label("Order:");
        TextArea summaryArea = new TextArea();
        summaryArea.setEditable(false);
        summaryArea.setPrefRowCount(8);

        VBox bottomBox = new VBox(6, feedbackLabel, summaryTitle, summaryArea);
        bottomBox.setPadding(new Insets(10));

        // --- 5. Event Handling (Calling an OOP class method after a button click) ---

        // Hamburger menu button
        btnBeef.setOnAction(e -> {
            currentBurger = BurgerMenu.createBurger("Beef Burger");
            burgerDetailArea.setText(currentBurger.getBurgerInfo());
            feedbackLabel.setText("Selected Beef Burger with standard ingredients.");
            waitingClearConfirm = false;
        });

        btnChicken.setOnAction(e -> {
            currentBurger = BurgerMenu.createBurger("Chicken Burger");
            burgerDetailArea.setText(currentBurger.getBurgerInfo());
            feedbackLabel.setText("Selected Chicken Burger with standard ingredients.");
            waitingClearConfirm = false;
        });

        btnFish.setOnAction(e -> {
            currentBurger = BurgerMenu.createBurger("Fish Burger");
            burgerDetailArea.setText(currentBurger.getBurgerInfo());
            feedbackLabel.setText("Selected Fish Burger with standard ingredients.");
            waitingClearConfirm = false;
        });

        // Add ingredients button
        for (int i = 0; i < extraMenu.length; i++) {
            final int idx = i;
            addButtons[i].setOnAction(e -> {
                String msg = currentBurger.addIngredient(extraMenu[idx]);
                burgerDetailArea.setText(currentBurger.getBurgerInfo());
                feedbackLabel.setText(msg);
                waitingClearConfirm = false;
            });
        }

        // Remove ingredient button (case-insensitive)
        btnRemove.setOnAction(e -> {
            String nameInput = removeField.getText().trim();
            if (nameInput.equals("")) {
                feedbackLabel.setText("Please enter an ingredient name to remove.");
                return;
            }
            Ingredient target = currentBurger.findIngredientByName(nameInput);
            String msg = currentBurger.removeIngredient(target);
            burgerDetailArea.setText(currentBurger.getBurgerInfo());
            feedbackLabel.setText(msg);
            removeField.setText("");
            waitingClearConfirm = false;
        });

        // Add to order and refresh order summary (check quantity 1-5)
        btnAddOrder.setOnAction(e -> {
            waitingClearConfirm = false;
            btnClear.setText("Clear Order");

            String qtyText = qtyField.getText().trim();
            int qty = 0;

            // Simple check to see if the input consists solely of digits
            if (qtyText.equals("1")) {
                qty = 1;
            } else if (qtyText.equals("2")) {
                qty = 2;
            } else if (qtyText.equals("3")) {
                qty = 3;
            } else if (qtyText.equals("4")) {
                qty = 4;
            } else if (qtyText.equals("5")) {
                qty = 5;
            } else {
                feedbackLabel.setText("Invalid quantity! Please enter a number from 1 to 5.");
                return;
            }

            if (orderCount >= orderBurgers.length) {
                feedbackLabel.setText("Order list is full.");
                return;
            }

            orderBurgers[orderCount] = currentBurger;
            orderQuantities[orderCount] = qty;
            orderCount++;
            qtyField.setText("");

            // Regenerate the current burger object to facilitate adding another burger to the order.
            currentBurger = BurgerMenu.createBurger(currentBurger.getBurgerName());
            burgerDetailArea.setText(currentBurger.getBurgerInfo());

            summaryArea.setText(buildOrderSummary(orderBurgers, orderQuantities, orderCount));
            feedbackLabel.setText("Added " + qty + " burger(s) to order!");
        });

        // Clear order button (first click prompts for confirmation; a second click confirms the clearing)
        btnClear.setOnAction(e -> {
            if (!waitingClearConfirm) {
                waitingClearConfirm = true;
                btnClear.setText("Confirm Clear?");
                feedbackLabel.setText("Click 'Confirm Clear?' again to clear the whole order, or perform another action to cancel.");
            } else {
                orderCount = 0;
                waitingClearConfirm = false;
                btnClear.setText("Clear Order");
                summaryArea.setText("");
                feedbackLabel.setText("Order has been cleared.");
            }
        });

        // --- 6. Overall Layout and Display Window ---
        BorderPane root = new BorderPane();
        root.setTop(topBox);
        root.setLeft(addBox);
        root.setCenter(centerBox);
        root.setBottom(bottomBox);

        Scene scene = new Scene(root, 780, 620);
        stage.setTitle("Burger Order Station");
        stage.setScene(scene);
        stage.show();
    }

    // Construct the summary text for the total order
    private String buildOrderSummary(Burger[] burgers, int[] quantities, int count) {
        String text = "===== ORDER SUMMARY =====\n";
        double grandTotal = 0;
        int grandCalories = 0;

        for (int i = 0; i < count; i++) {
            double itemTotal = burgers[i].calculatePrice() * quantities[i];
            int itemCal = burgers[i].calculateCalories() * quantities[i];
            grandTotal = grandTotal + itemTotal;
            grandCalories = grandCalories + itemCal;

            text = text + "#" + (i + 1) + "\nItem:	\t\t\t"  + burgers[i].getBurgerName() + " ( Qty: " + quantities[i] + " )"
                    + "\nSUBTOTAL : \t\t\tRM " + String.format("%.2f", itemTotal)
                    + "\nITEM IN KCAL :\t\t\t" + itemCal + " kcal\n\n";
        }

        text = text + "-----------------------------\n";
        text = text + "TOTAL PRICE: \t\t\t\t\t\tRM " + String.format("%.2f", grandTotal) + "\n";
        text = text + "TOTAL CALORIES: \t\t\t\t\t" + grandCalories + " kcal";
        return text;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
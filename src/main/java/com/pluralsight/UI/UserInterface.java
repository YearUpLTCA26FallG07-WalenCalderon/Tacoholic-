package com.pluralsight.UI;

import com.pluralsight.Enums.DrinkSize;
import com.pluralsight.Enums.Sauce;
import com.pluralsight.Enums.SideType;
import com.pluralsight.Enums.Taco.Shell;
import com.pluralsight.Enums.Taco.TacoSize;
import com.pluralsight.Enums.Taco.Topping.CheeseType;
import com.pluralsight.Enums.Taco.Topping.MeatType;
import com.pluralsight.Enums.Taco.Topping.RegularToppingType;
import com.pluralsight.Models.Order;
import com.pluralsight.Models.Products.*;
import com.pluralsight.Models.Products.Toppings.Cheese;
import com.pluralsight.Models.Products.Toppings.Meat;
import com.pluralsight.Models.Products.Toppings.RegularTopping;
import com.pluralsight.Models.Products.Toppings.Topping;
import com.pluralsight.Persistence.Receipt;
import com.pluralsight.Persistence.ReceiptManager;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class UserInterface  {

    public static void homeScreen() {

        String logo = Ascii.homeScreenLogo();
        System.out.print(logo);

        String[] options = {"New Order"};
        do {
            System.out.print(format("Main menu", options, "Exit"));
            int choice = Console.promptForMenuNumber("Enter your choice: ", options.length);

            switch (choice) {
                case 1 -> orderScreen();
                case 0 -> {
                    return;
                }
            }
        }while(true);

    }



    public static void orderScreen() {
        String logo = Ascii.orderScreenLogo();
        System.out.print(logo);

        Order order = new Order(List.of());
        String[] options = {"Add Taco", "Add Drink", "Add Chips & Salsa", "Checkout"};
        do {

            if(!order.getItems().isEmpty()) {
                System.out.println("Your cart: ");
                System.out.print(order.getDetails());// printing the cart
            }
            if(order.getItems().isEmpty()) {
                System.out.println("Your cart is empty.");
            }

            System.out.print(format("Order menu", options, "Cancel Order"));
            int choice = Console.promptForMenuNumber("Enter your choice: ", options.length);

            switch (choice) {
                case 1 -> processAddtaco(order);
                case 2 -> processAddDrink(order);
                case 3 -> processAddChipsAndSalsa(order);
                case 4 -> {
                    if (processCheckout(order)) {
                        return;
                    }
                }
                case 0 -> {
                    return;
                }
            }
        }while(true);

    }

    private static void processAddChipsAndSalsa(Order order) {
        System.out.print(Ascii.addChipsAndSalsaLogo());
        Sauce[] sauces = Sauce.values();
        System.out.print(format("Salsa for chips", sauces, "Back to order"));

        int choice = Console.promptForMenuNumber("Choose a salsa: ", sauces.length);
        if (choice == 0) {
            return;
        }

        Sauce sauce = sauces[choice - 1];
        ChipsAndSalsa chipsAndSalsa = new ChipsAndSalsa(sauce);
        order.addItem(chipsAndSalsa);
        Color.printSuccess("Chips and salsa added Successfully.");
        System.out.println("Chips & salsa selection: " + menuLabel(sauce));
    }

    private static void processAddDrink(Order order) {
        System.out.print(Ascii.addDrinkLogo());
        DrinkSize[] sizes = DrinkSize.values();
        System.out.print(format("Drink size", sizes, "Back to order"));

        int choice = Console.promptForMenuNumber("Choose a drink size: ", sizes.length);
        if (choice == 0) {
            return;
        }

        String flavor = Console.promptForString("Enter a drink flavor (0 to go back): ");
        if (flavor.trim().equals("0")) {
            return;
        }

        DrinkSize size = sizes[choice - 1];
        Drink drink = new Drink(size, flavor.trim());
        order.addItem(drink);
        Color.printSuccess("Drink added successfully.");
        System.out.printf("Drink selection: %s, %s%n", menuLabel(size), flavor.trim());
    }



    // Collects the selections for one taco and adds it to the order when the customer finishes.
    private static void processAddtaco(Order order) {
        System.out.print(Ascii.addTacoLogo());
        // Use the same enum values to display the options and look up the selection.
        TacoSize[] sizes = TacoSize.values();
        System.out.print(format("Taco size", sizes, "Back to order"));

        int sizeChoice = Console.promptForMenuNumber("Choose a size: ", sizes.length);
        if (sizeChoice == 0) {
            return;
        }

        Shell[] shells = Shell.values();
        System.out.print(format("Shell", shells, "Back to order"));

        int shellChoice = Console.promptForMenuNumber("Choose a Shell: ", shells.length);
        if (shellChoice == 0) {
            return;
        }

        // Menu numbers start at 1, and array indexes start at 0.
        TacoSize size = sizes[sizeChoice - 1];
        Shell shell = shells[shellChoice - 1];
        // These lists hold the ingredients selected for this taco.
        List<Topping> toppings = chooseToppings(size);
        List<Sauce> sauces = chooseSauces();
        List<Side> sides = chooseSides();

        char covered = Console.promptForChar("Cover with salsa and queso? (Y/N, 0 to cancel): ", "YN0");
        if (covered == '0') {
            return;
        }

        // Add the taco only after the customer has passed the cancellation prompts.
        Taco taco = new Taco(size, shell, toppings, sauces, sides, covered == 'Y');
        order.addItem(taco);
        Color.printSuccess("Taco added successfully.");
        System.out.printf("\n Taco added ($%.2f)%n%s%n \n", taco.getPrice(), taco.getDetails());
    }

    // Builds the list of toppings selected for the taco.
    public static List<Topping> chooseToppings(TacoSize size) {
        List<Topping> toppings = new ArrayList<>();

        // A null result means the customer skipped that ingredient.
        Meat meat = chooseMeat(size);
        if (meat != null) {
            toppings.add(meat);
        }

        Cheese cheese = chooseCheese(size);
        if (cheese != null) {
            toppings.add(cheese);
        }

        addRegularToppings(toppings);
        return toppings;
    }

    // Returns the selected meat and its quantity, or null if the customer skips it.
    private static Meat chooseMeat(TacoSize size) {
        MeatType[] meats = MeatType.values();
        System.out.print(format("Meat", meats, "Skip meat"));

        int choice = Console.promptForMenuNumber("Choose meat: ", meats.length);
        if (choice == 0) {
            return null;
        }

        // The menu choice identifies the meat. The extra prompt sets the portion size.
        MeatType selectedMeat = meats[choice - 1];
        Meat meat = new Meat(1, selectedMeat);
        String prompt = String.format(Locale.US, "Extra %s (+$%.2f)? (Y/N): ",
                menuLabel(selectedMeat), meat.getExtraPrice(size));
        if (Console.promptForChar(prompt, "YN") == 'Y') {
            meat.setQuantity(2);
        }
        return meat;
    }

    // Returns the selected cheese and its quantity, or null if the customer skips it.
    private static Cheese chooseCheese(TacoSize size) {
        CheeseType[] cheeses = CheeseType.values();
        System.out.print(format("Cheese", cheeses, "Skip cheese"));

        int choice = Console.promptForMenuNumber("Choose cheese: ", cheeses.length);
        if (choice == 0) {
            return null;
        }

        CheeseType selectedCheese = cheeses[choice - 1];
        Cheese cheese = new Cheese(1, selectedCheese);
        String prompt = String.format(Locale.US, "Extra %s (+$%.2f)? (Y/N): ",
                menuLabel(selectedCheese), cheese.getExtraPrice(size));
        if (Console.promptForChar(prompt, "YN") == 'Y') {
            cheese.setQuantity(2);
        }
        return cheese;
    }

    // Adds regular toppings to the taco until the customer enters 0.
    private static void addRegularToppings(List<Topping> toppings) {
        RegularToppingType[] options = RegularToppingType.values();
        System.out.print(format("Regular toppings", options, "Done with regular toppings"));

        // Each flag tracks whether the topping at that index has been selected.
        boolean[] selected = new boolean[options.length];
        int choice = Console.promptForMenuNumber("Choose a regular topping: ", options.length);
        while (choice != 0) {
            int index = choice - 1;
            if (selected[index]) {
                System.out.println("Already selected.");
            } else {
                String name = options[index].name().replace('_', ' ');
                char extra = Console.promptForChar(
                        "Extra " + menuLabel(options[index]) + " (included)? (Y/N): ", "YN");
                int quantity = extra == 'Y' ? 2 : 1;
                toppings.add(new RegularTopping(quantity, name));
                selected[index] = true;
            }
            choice = Console.promptForMenuNumber("Choose a regular topping: ", options.length);
        }
    }

    // Returns the sauces selected before the customer enters 0.
    private static List<Sauce> chooseSauces() {
        Sauce[] options = Sauce.values();
        System.out.print(format("Sauces", options, "Done with sauces"));

        List<Sauce> sauces = new ArrayList<>();
        int choice = Console.promptForMenuNumber("Choose a sauce: ", options.length);
        while (choice != 0) {
            Sauce selectedSauce = options[choice - 1];
            // Use the list to check whether the sauce has already been added.
            if (sauces.contains(selectedSauce)) {
                System.out.println("Already selected.");
            } else {
                sauces.add(selectedSauce);
            }
            choice = Console.promptForMenuNumber("Choose a sauce: ", options.length);
        }
        return sauces;
    }

    // Creates one Side object for each selected side and adds it to the list.
    private static List<Side> chooseSides() {
        SideType[] options = SideType.values();
        System.out.print(format("Sides", options, "Done with sides"));

        List<Side> sides = new ArrayList<>();
        // Track each selected side so it can only be added once.
        boolean[] selected = new boolean[options.length];
        int choice = Console.promptForMenuNumber("Choose a side: ", options.length);
        while (choice != 0) {
            int index = choice - 1;
            if (selected[index]) {
                System.out.println("Already selected.");
            } else {
                sides.add(new Side(options[index]));
                selected[index] = true;
            }
            choice = Console.promptForMenuNumber("Choose a side: ", options.length);
        }
        return sides;
    }

    private static String format(String title, Object[] options, String zeroLabel) {
        String border = "+-----+--------------------------------+" + System.lineSeparator();
        StringBuilder table = new StringBuilder(System.lineSeparator());

        table.append(border);
        table.append(String.format("| No. | %-30s |%n", title));
        table.append(border);

        for (int i = 0; i < options.length; i++) {
            String label = options[i] instanceof Enum<?> option
                    ? menuLabel(option)
                    : options[i].toString();
            table.append(String.format("| %3d | %-30s |%n", i + 1, label));
        }

        table.append(String.format("| %3d | %-30s |%n", 0, zeroLabel));
        return table.append(border).toString();
    }

    // Formats an enum name for display in the menu.
    private static String menuLabel(Enum<?> option) {
        if (option == TacoSize.THREE_TACO_PLATE) {
            return "3-Taco";
        }

        return option.name().replace('_', ' ').toLowerCase(Locale.ROOT);
    }

    private static boolean processCheckout(Order order) {
        if (!order.canCheckOut()) {
            System.out.println("Add at least one item before checkout.");
            return false;
        }

        actualOrderScreen(order);
        String[] options = {"Confirm Order"};
        System.out.print(format("Checkout", options, "Cancel Order"));
        int choice = Console.promptForMenuNumber("Enter your choice: ", options.length);
        if (choice == 0) {
            System.out.println("Order cancelled.");
            return true;
        }

        Receipt receipt = order.getReceipt();
        ReceiptManager receiptManager = new ReceiptManager("receipts");
        try {
            String filePath = receiptManager.saveReceipt(receipt);
            System.out.println();
            System.out.print(receipt.format());
            System.out.println("Receipt saved to " + filePath);
            return true;
        } catch (IOException exception) {
            Color.printError("Could not save the receipt: " + exception.getMessage());
            return false;
        }
    }
    //Shows the actual order on the screen
    private static void actualOrderScreen(Order order) {
        System.out.println(Ascii.actualOrderScreenLogo());
        printOrderSummary(order);
        System.out.print(order.getDetails());
        System.out.printf("Total: $%.2f%n", order.getPrice());

    }

    private static void printOrderSummary(Order order) {

            int tacos = 0 ;
            int drinks = 0;
            int chips = 0;
            int sides = 0;

            for (Product item : order.getItems()) {
                if (item instanceof Taco taco) {
                    tacos++;
                    sides += taco.getSides().size();
                } else if (item instanceof Drink) {
                    drinks++;
                } else if (item instanceof ChipsAndSalsa) {
                    chips++;
                }
            }


            System.out.printf("Tacos: %d | Drinks: %d | Chips & Salsa: %d | Sides: %d%n",
                tacos, drinks, chips, sides);
            }
}
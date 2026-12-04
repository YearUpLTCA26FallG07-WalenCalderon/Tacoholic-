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

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class UserInterface  {

    public static void homeScreen() {

        String logo = Ascii.homeScreenLogo();
        System.out.print(logo);

        do {
            System.out.printf("""
                    o 1) New Order
                    o 0) Exit
                    """);
            int choice = Console.promptForMenuNumber("Enter your choice: ", 1);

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
        do {

            if(!order.getItems().isEmpty()) {
                System.out.println("Your cart: ");
                System.out.print(order.getDetails());// printing the cart
            }
            if(order.getItems().isEmpty()) {
                System.out.println("Your cart is empty.");
            }

            System.out.printf("""
                    o 1) Add Taco
                    o 2) Add Drink
                    o 3) Add Chips & Salsa
                    o 4) Checkout
                    o 0) Cancel Order
                    """);
            int choice = Console.promptForMenuNumber("Enter your choice: ", 4);

            switch (choice) {
                case 1 -> processAddtaco(order);
                case 2 -> processAddDrink(order);
                case 3 -> processAddChipsAndSalsa(order);
                case 4 -> processCheckout(order);
                case 0 -> {
                    return;
                }
            }
        }while(true);

    }

    private static void processAddChipsAndSalsa(Order order) {
        Sauce[] sauces = Sauce.values();
        for (int i = 0; i < sauces.length; i++) {
            System.out.printf("%d) %s%n", i + 1, menuLabel(sauces[i]));
        }
        System.out.println("0) Back to order");

        int choice = Console.promptForMenuNumber("Choose a salsa: ", sauces.length);
        if (choice == 0) {
            return;
        }

        Sauce sauce = sauces[choice - 1];
        ChipsAndSalsa chipsAndSalsa = new ChipsAndSalsa(sauce);
        order.addItem(chipsAndSalsa);
        System.out.println("Chips & salsa selection: " + menuLabel(sauce));
    }

    private static void processAddDrink(Order order) {
        DrinkSize[] sizes = DrinkSize.values();
        for (int i = 0; i < sizes.length; i++) {
            System.out.printf("%d) %s%n", i + 1, menuLabel(sizes[i]));
        }
        System.out.println("0) Back to order");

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
        System.out.printf("Drink selection: %s, %s%n", menuLabel(size), flavor.trim());
    }



    // Collects the selections for one taco and adds it to the order when the customer finishes.
    private static void processAddtaco(Order order) {
        // Use the same enum values to display the options and look up the selection.
        TacoSize[] sizes = TacoSize.values();
        for (int i = 0; i < sizes.length; i++) {
            System.out.printf("%d) %s%n", i + 1, menuLabel(sizes[i]));
        }
        System.out.println("0) Back to order");

        int sizeChoice = Console.promptForMenuNumber("Choose a size: ", sizes.length);
        if (sizeChoice == 0) {
            return;
        }

        Shell[] shells = Shell.values();
        for (int i = 0; i < shells.length; i++) {
            System.out.printf("%d) %s%n", i + 1, menuLabel(shells[i]));
        }
        System.out.println("0) Back to order");

        int shellChoice = Console.promptForMenuNumber("Choose a Shell: ", shells.length);
        if (shellChoice == 0) {
            return;
        }

        // Menu numbers start at 1, and array indexes start at 0.
        TacoSize size = sizes[sizeChoice - 1];
        Shell shell = shells[shellChoice - 1];
        // These lists hold the ingredients selected for this taco.
        List<Topping> toppings = chooseToppings();
        List<Sauce> sauces = chooseSauces();
        List<Side> sides = chooseSides();

        char covered = Console.promptForChar("Cover with salsa and queso? (Y/N, 0 to cancel): ", "YN0");
        if (covered == '0') {
            return;
        }

        // Add the taco only after the customer has passed the cancellation prompts.
        Taco taco = new Taco(size, shell, toppings, sauces, sides, covered == 'Y');
        order.addItem(taco);
        System.out.printf("\n Taco added ($%.2f)%n%s%n \n", taco.getPrice(), taco.getDetails());
    }

    // Builds the list of toppings selected for the taco.
    public static List<Topping> chooseToppings() {
        List<Topping> toppings = new ArrayList<>();

        // A null result means the customer skipped that ingredient.
        Meat meat = chooseMeat();
        if (meat != null) {
            toppings.add(meat);
        }

        Cheese cheese = chooseCheese();
        if (cheese != null) {
            toppings.add(cheese);
        }

        addRegularToppings(toppings);
        return toppings;
    }

    // Returns the selected meat and its quantity, or null if the customer skips it.
    private static Meat chooseMeat() {
        MeatType[] meats = MeatType.values();
        for (int i = 0; i < meats.length; i++) {
            System.out.printf("%d) %s%n", i + 1, meats[i].name().replace('_', ' '));
        }
        System.out.println("0) Skip meat");

        int choice = Console.promptForMenuNumber("Choose meat: ", meats.length);
        if (choice == 0) {
            return null;
        }

        // The menu choice identifies the meat. The extra prompt sets the portion size.
        MeatType selectedMeat = meats[choice - 1];
        char extra = Console.promptForChar("Extra meat? (Y/N): ", "YN");
        int quantity = extra == 'Y' ? 2 : 1;
        return new Meat(quantity, selectedMeat);
    }

    // Returns the selected cheese and its quantity, or null if the customer skips it.
    private static Cheese chooseCheese() {
        CheeseType[] cheeses = CheeseType.values();
        for (int i = 0; i < cheeses.length; i++) {
            System.out.printf("%d) %s%n", i + 1, cheeses[i].name().replace('_', ' '));
        }
        System.out.println("0) Skip cheese");

        int choice = Console.promptForMenuNumber("Choose cheese: ", cheeses.length);
        if (choice == 0) {
            return null;
        }

        CheeseType selectedCheese = cheeses[choice - 1];
        char extra = Console.promptForChar("Extra cheese? (Y/N): ", "YN");
        int quantity = extra == 'Y' ? 2 : 1;
        return new Cheese(quantity, selectedCheese);
    }

    // Adds regular toppings to the taco until the customer enters 0.
    private static void addRegularToppings(List<Topping> toppings) {
        RegularToppingType[] options = RegularToppingType.values();
        for (int i = 0; i < options.length; i++) {
            System.out.printf("%d) %s%n", i + 1, options[i].name().replace('_', ' '));
        }
        System.out.println("0) Done with regular toppings");

        // Each flag tracks whether the topping at that index has been selected.
        boolean[] selected = new boolean[options.length];
        int choice = Console.promptForMenuNumber("Choose a regular topping: ", options.length);
        while (choice != 0) {
            int index = choice - 1;
            if (selected[index]) {
                System.out.println("Already selected.");
            } else {
                String name = options[index].name().replace('_', ' ');
                char extra = Console.promptForChar("Extra " + name + "? (Y/N): ", "YN");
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
        for (int i = 0; i < options.length; i++) {
            System.out.printf("%d) %s%n", i + 1, options[i].name().replace('_', ' '));
        }
        System.out.println("0) Done with sauces");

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
        for (int i = 0; i < options.length; i++) {
            System.out.printf("%d) %s%n", i + 1, options[i].name().replace('_', ' '));
        }
        System.out.println("0) Done with sides");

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

    // Formats an enum name for display in the menu.
    private static String menuLabel(Enum<?> option) {
        if (option == TacoSize.THREE_TACO_PLATE) {
            return "3-Taco";
        }

        String label = option.name().replace('_', ' ').toLowerCase(Locale.ROOT);
        return option.name().replace('_', ' ').toLowerCase(Locale.ROOT);
    }

    private static void processCheckout(Order order) {

        if (!order.canCheckOut()) {
            System.out.println("You must enter atleast one Item");
            return;
        }
        actualOrderScreen(order);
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
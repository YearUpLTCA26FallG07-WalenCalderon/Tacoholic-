package com.pluralsight.UI;

import com.pluralsight.Models.Order;
import com.pluralsight.Models.Products.Taco;
import com.pluralsight.Models.Products.Toppings.Topping;
import com.pluralsight.UI.Console;

import java.util.ArrayList;
import java.util.List;

public class UserInterface  {

    public static void homeScreen() {

        String logo = Ascii.homeScreenLogo();
        System.out.print(logo);

        int choice;
        do {
            System.out.printf("""
                    o 1) New Order
                    o 0) Exit
                    """);
            choice = Console.promptForInt("Enter your choice: ");

            switch (choice) {
                case 1 -> orderScreen();
                case 0 -> {
                    return;
                }
                default -> System.out.println("Invalid choice try again!");
            }
        }while(true);

    }



    public static void orderScreen() {
        String logo = Ascii.orderScreenLogo();
        System.out.print(logo);

        int choice;
        Order order = new Order(List.of());
        do {
            System.out.printf("""
                    o 1) Add Taco
                    o 2) Add Drink
                    o 3) Add Chips & Salsa
                    o 4) Checkout
                    o 0) Cancel Order
                    """);
            choice = Console.promptForInt("Enter your choice: ");

            switch (choice) {
                case 1 -> processAddtaco(order);
                case 2 -> processAddDrink(order);
                case 3 -> processAddChipsAndSalsa(order);
                case 4 -> processCheckout(order);
                case 0 -> {
                    return;
                }
                default -> System.out.println("Invalid choice try again!");
            }
        }while(true);

    }

    private static void processAddChipsAndSalsa(Order order) {
        String[] sauces = {"Salsa verde", "Salsa roja", "Chipotle", "Habanero", "Extra hot"};

        for (int i = 0; i < sauces.length; i++) {
            System.out.printf("%d) %s%n", i + 1, sauces[i]);
        }
        System.out.println("0) Back to order");

        char choice = Console.promptForChar("Choose a salsa: ", "012345");
        if (choice == '0') {
            return;
        }

        System.out.println("Chips & salsa selection: " + sauces[choice - '1']);
    }

    private static void processAddDrink(Order order) {
        String[] sizes = {"Small", "Medium", "Large"};

        System.out.println("""
        1) Small
        2) Medium
        3) Large
        0) Back to order
        """);
        char choice = Console.promptForChar("Choose a drink size: ", "0123");
        if (choice == '0') {
            return;
        }

        String flavor = Console.promptForString("Enter a drink flavor (0 to go back): ");
        if (flavor.trim().equals("0")) {
            return;
        }

        System.out.printf("Drink selection: %s, %s%n", sizes[choice - '1'], flavor.trim());
    }

    private static void processCheckout(Order order) {
        System.out.println("Checkout is pending until the order is connected.");
    }

    private static void processAddtaco(Order order) {
        String[] sizes = {"Single", "3-Taco", "Burrito"};
        String[] shells = {"Corn", "Flour", "Hard shell", "Bowl"};
        int number = 1;
        for (String size : sizes) {
            System.out.printf("%d) %s%n", number,size);
            number++;
        }
        System.out.println("0) Back to order");

        char sizeChoice = Console.promptForChar("Choose a size: ", "0123");
        if (sizeChoice == '0') {
            return;
        }

        number = 1;
        for (String shell : shells) {
            System.out.printf("%d) %s%n", number,shell);
            number++;
        }
        System.out.println("0) Back to order");

        char shellChoice = Console.promptForChar("Choose a Shell: ", "01234");
        if (shellChoice == '0') {
            return;
        }

        List<Topping> toppings = new ArrayList<>();

        System.out.println();
        do {
            System.out.println("Press Enter to skip a topping. Include any extras in your answer.");
            String meat = Console.promptForOptionalString("Meat: ");
            String cheese = Console.promptForOptionalString("Cheese: ");
            String otherToppings = Console.promptForOptionalString("Other toppings: ");
            String selectSauces = Console.promptForOptionalString("Sauces: ");
        }while()


        System.out.println("""
                1) Cover with salsa and queso
                2) Leave uncovered
                0) Back to order
                """);
        char coveredChoice = Console.promptForChar("Enter your choice: ", "012");
        if (coveredChoice == '0') {
            return;
        }


        System.out.printf("Taco selection: %s, %s%n", sizes[sizeChoice - '1'], shells[shellChoice - '1']);
        if (!meat.isEmpty()) {
            System.out.println("Meat: " + meat);
        }
        if (!cheese.isEmpty()) {
            System.out.println("Cheese: " + cheese);
        }
        if (!otherToppings.isEmpty()) {
            System.out.println("Other toppings: " + otherToppings);
        }
        if (!selectSauces.isEmpty()) {
            System.out.println("Sauces: " + selectSauces);
        }
        if (coveredChoice == '1') {
            System.out.println("Covered with salsa and queso.");
        }

        Taco taco = new Taco(shellChoice, otherToppings,);

        order.addItem();

    }

}

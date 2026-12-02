package com.pluralsight.UI;

import com.Pluralsight.UI.Console;

public class UserInterface  {


    public static void homeScreen() {

        String logo = Ascii.homeScreenLogo();

        int choice = 0;
        System.out.printf("""
                o 1) New Order
                o 2) Exit
                """);
        Console.promptForInt("Enter your choice: ");

        do {
            switch (choice) {
                case 1 -> orderScreen();
                case 2 -> {break;}
                default -> System.out.println("Invalid choice try again!");
            }
        }while(true);

    }


    public static void orderScreen() {
        String logo = Ascii.orderScreenLogo();

        int choice = 0;
        System.out.printf("""
                o 1) Add Taco
                o 2) Add Drink
                o 3) Add Chips & Salsa
                o 4) Checkout
                o 0) Cancel Order
                """);
        choice = Console.promptForInt("Enter your choice: ");

        do {
            switch (choice) {
                case 1 -> processAddtaco();
                case 2 -> processAddDrink();
                case 3 -> processAddChipsAndSalsa();
                case 4 -> //todo CheckOut
                case 0 -> //todo Cancel order and go back
                default -> System.out.println("Invalid choice try again!");
            }
        }while(true);

    }

    private static void processAddChipsAndSalsa() {
        
    }

    private static void processAddDrink() {

    }

    private static void processAddtaco() {

        String tacoShell = ;



        do {
            System.out.printf("""
                o Taco size:
                o 1) Single
                o 2) 3-Taco
                o 3) Burrito
                o 0) Cancel Order
                """);
            tacoShell = Console.promptForString("Enter your choice: ");
        }while(tacoShell);

    }

        System.out.println();
        String meat = Console.promptForString();
        String cheese = Console.promptForString("");
        String otherToppings = Console.promptForString("");
        String selectSauces = Console.promptForString("");



    }

}

package javaintro;

import java.util.Scanner;

public class Assignment1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		        double totalPrice = 0;
		        char continueOrder;

		        System.out.println("--- Welcome to Vcube Food Court ---");

		        do {

		            System.out.println("\nMain Menu:");
		            System.out.println("1: Pizza");
		            System.out.println("2: Burger");
		            System.out.println("3: Drinks");
		            System.out.print("Please select your choice (1-3): ");

		            int menuChoice = sc.nextInt();

		            switch (menuChoice) {

		                case 1:
		                    // Pizza Menu
		                    System.out.println("\nPizza Menu:");
		                    System.out.println("1: Veg Pizza");
		                    System.out.println("2: Paneer Pizza");
		                    System.out.println("3: Chicken Pizza");
		                    System.out.println("4: Chicken Cheese Pizza");
		                    System.out.print("Please select your pizza: ");

		                    int pizzaChoice = sc.nextInt();

		                    switch (pizzaChoice) {

		                        case 1:
		                            System.out.println("Item: Veg Pizza / Price: $12.00");
		                            totalPrice += 12;
		                            break;

		                        case 2:
		                            System.out.println("Item: Paneer Pizza / Price: $15.00");
		                            totalPrice += 15;
		                            break;

		                        case 3:
		                            System.out.println("Item: Chicken Pizza / Price: $20.00");
		                            totalPrice += 20;
		                            break;

		                        case 4:
		                            System.out.println("Item: Chicken Cheese Pizza / Price: $25.00");
		                            totalPrice += 25;
		                            break;

		                        default:
		                            System.out.println("Invalid pizza choice!");
		                    }
		                    break;

		                case 2:
		                    // Burger Menu
		                    System.out.println("\nBurger Menu:");
		                    System.out.println("1: Veg Burger");
		                    System.out.println("2: Chicken Cheese Burger");
		                    System.out.println("3: Zinger Garlic Cheese Burger");
		                    System.out.print("Please select your burger: ");

		                    int burgerChoice = sc.nextInt();

		                    switch (burgerChoice) {

		                        case 1:
		                            System.out.println("Item: Veg Burger / Price: $15.00");
		                            totalPrice += 15;
		                            break;

		                        case 2:
		                            System.out.println("Item: Chicken Cheese Burger / Price: $20.00");
		                            totalPrice += 20;
		                            break;

		                        case 3:
		                            System.out.println("Item: Zinger Garlic Cheese Burger / Price: $25.00");
		                            totalPrice += 25;
		                            break;

		                        default:
		                            System.out.println("Invalid burger choice!");
		                    }
		                    break;

		                case 3:
		                    // Drinks Menu
		                    System.out.println("\nDrinks Menu:");
		                    System.out.println("1: Cool Drinks");
		                    System.out.println("2: Juices");
		                    System.out.println("3: Mocktails");
		                    System.out.println("4: Soda");
		                    System.out.print("Please select your drink: ");

		                    int drinkChoice = sc.nextInt();

		                    switch (drinkChoice) {

		                        case 1:
		                            System.out.println("Item: Cool Drinks / Price: $15.00");
		                            totalPrice += 15;
		                            break;

		                        case 2:
		                            System.out.println("Item: Juices / Price: $20.00");
		                            totalPrice += 20;
		                            break;

		                        case 3:
		                            System.out.println("Item: Mocktails / Price: $25.00");
		                            totalPrice += 25;
		                            break;

		                        case 4:
		                            System.out.println("Item: Soda / Price: $15.00");
		                            totalPrice += 15;
		                            break;

		                        default:
		                            System.out.println("Invalid drink choice!");
		                    }
		                    break;

		                default:
		                    System.out.println("Invalid main menu choice!");
		            }

		            // Continue ordering
		            System.out.print("\nDo you want to order more? (y/n): ");
		            continueOrder = sc.next().charAt(0);

		        } while (continueOrder == 'y' || continueOrder == 'Y');

		        // Final Bill
		        System.out.println("\n------ FINAL BILL ------");
		        System.out.println("Total Price: $" + totalPrice);
		        System.out.println("--- Thank You For Visiting Vcube Food Court ---");
		        {
		        sc.close();
		    }
       }
		

	}



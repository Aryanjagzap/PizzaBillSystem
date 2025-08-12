import java.util.Scanner;

public class PizzaBillGenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        final String RESET = "\u001B[0m";
        final String BOLD = "\u001B[1m";
        final String CYAN = "\u001B[36m";
        final String GREEN = "\u001B[32m";

        System.out.println(BOLD + CYAN + "🍕 Welcome to Pizzamania! 🍕" + RESET);
        System.out.println(GREEN + "Select Pizza Type:" + RESET);
        System.out.println("1. Veg Pizza");
        System.out.println("2. Non-Veg Pizza");
        System.out.println("3. Deluxe Veg Pizza");
        System.out.println("4. Deluxe Non-Veg Pizza");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        Pizza pizza = null;

        switch (choice) {
            case 1:
                pizza = new Pizza(true);
                askForExtras(pizza, sc);
                break;
            case 2:
                pizza = new Pizza(false);
                askForExtras(pizza, sc);
                break;
            case 3:
                pizza = new DeluxePizza(true);
                break;
            case 4:
                pizza = new DeluxePizza(false);
                break;
            default:
                System.out.println("Invalid choice!");
                System.exit(0);
        }

        System.out.print("Do you want Take Away? (Y/N): ");
        char takeAwayChoice = sc.next().charAt(0);
        if (takeAwayChoice == 'Y' || takeAwayChoice == 'y') {
            pizza.takeAway();
        }

        pizza.getBill();
        sc.close();
    }

    private static void askForExtras(Pizza pizza, Scanner sc) {
        System.out.print("Do you want Extra Cheese? (Y/N): ");
        char cheeseChoice = sc.next().charAt(0);
        if (cheeseChoice == 'Y' || cheeseChoice == 'y') {
            pizza.addExtraCheese();
        }

        System.out.print("Do you want Extra Toppings? (Y/N): ");
        char toppingsChoice = sc.next().charAt(0);
        if (toppingsChoice == 'Y' || toppingsChoice == 'y') {
            pizza.addExtraToppings();
        }
    }
}

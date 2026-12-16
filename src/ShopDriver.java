import java.util.Scanner;

/**
 * Provides an interactive console interface for the
 * ice cream shop simulator.
 * Handles user input, menu navigation, and shop operations.
 */
public class ShopDriver {

    /**
     * Runs the ice cream shop simulator.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Shop shop = new Shop();

        boolean running = true;

        System.out.println("Welcome to the Ice Cream Shop!");

        while (running) {

            System.out.printf(
                    "%nShop Balance: $%.2f%n",
                    shop.getBalance() / 100.0);

            System.out.println(
                    "Customers Waiting: "
                            + shop.getCustomerCount());

            displayMenu();

            int choice = readInt(scanner);

            switch (choice) {

                case 1:
                    shop.addCustomer();
                    System.out.println("A new customer has arrived!");
                    break;

                case 2:
                    if (shop.hasCustomers()) {
                        shop.getNextCustomer().printOrder();
                    } else {
                        System.out.println("No customers waiting.");
                    }
                    break;

                case 3:
                    System.out.println("1. Use a cone");
                    System.out.println("2. Use a cup");
                    int subchoice = readInt(scanner);
                    if (subchoice == 1) {
                        shop.startIceCream("cone");
                        System.out.println("New ice cream started.");
                    } else if (subchoice == 2) {
                        shop.startIceCream("cup");
                        System.out.println("New ice cream started.");
                    } else {
                        System.out.println("Invalid answer.");
                    }
                    break;

                case 4:
                    System.out.print("Scoop flavor: ");
                    shop.addScoop(new Scoop(scanner.nextLine()));
                    break;

                case 5:
                    displayToppings();
                    System.out.print("Topping type: ");
                    String type = scanner.nextLine().toLowerCase();
                    System.out.print("Topping name: ");
                    String name = scanner.nextLine();
                    System.out.print("Topping weight (grams): ");
                    switch (type) {
                        case "candy": shop.addTopping(new Candy(name, scanner.nextInt())); break;
                        case "crumble": shop.addTopping(new Crumble(name, scanner.nextInt())); break;
                        case "sauce": shop.addTopping(new Sauce(name, scanner.nextInt())); break;
                        default: scanner.nextInt(); System.out.println("Invalid type.");
                    }
                    break;

                case 6:
                    if (shop.hasCurrentIceCream()) {
                        System.out.println(shop.getCurrentIceCream());
                    } else {
                        System.out.println("No ice cream being prepared.");
                    }
                    break;

                case 7:
                    shop.serve();
                    break;

                case 8:
                    shop.discardIceCream();
                    System.out.println("Ice cream discarded.");
                    break;

                case 9:
                    displayStatistics(shop);
                    break;

                case 0:
                    running = false;
                    System.out.println("Thank you for playing!");
                    break;

                default:
                    System.out.println("Invalid menu option.");
                    break;
            }
        }

        scanner.close();
    }

    /**
     * Displays the main menu of the simulator.
     */
    public static void displayMenu() {

        System.out.println("\n================================");
        System.out.println("     ICE CREAM SHOP SIMULATOR");
        System.out.println("================================");

        System.out.println("1. Add customer");
        System.out.println("2. View next customer's order");
        System.out.println("3. Start making ice cream");
        System.out.println("4. Add scoop");
        System.out.println("5. Add topping");
        System.out.println("6. View current ice cream");
        System.out.println("7. Serve customer");
        System.out.println("8. Discard current ice cream");
        System.out.println("9. View shop statistics");
        System.out.println("0. Exit");

        System.out.print("\nEnter your choice: ");
    }

    /**
     * Displays the available ice cream toppings.
     */
    public static void displayToppings() {
        System.out.println("Topping selection (name, type, weight): ");
        System.out.println("Chocolate Sauce, sauce, 20g");
        System.out.println("Caramel, sauce, 20g");
        System.out.println("Strawberry Sauce, sauce, 20g");
        System.out.println("Oreo, crumble, 15g");
        System.out.println("Cookie Crumbs, crumble, 15g");
        System.out.println("Gummy Bears, candy, 10g");
        System.out.println("M&Ms, candy, 10g");
        System.out.println("Sprinkles, candy, 5g");
        System.out.println();
    }

    /**
     * Reads and validates an integer entered by the user.
     *
     * @param scanner scanner used to receive input
     * @return a valid integer
     */
    public static int readInt(Scanner scanner) {

        while (true) {

            if (scanner.hasNextInt()) {
                int number = scanner.nextInt();
                scanner.nextLine();
                return number;
            }

            System.out.print("Please enter a valid integer: ");
            scanner.nextLine();
        }
    }

    /**
     * Displays the current statistics of the shop.
     *
     * @param shop the shop whose statistics are displayed
     */
    public static void displayStatistics(Shop shop) {

        System.out.println("\n--- Shop Statistics ---");

        System.out.println(
                "Customers waiting: " + shop.getCustomerCount());

        System.out.println(
                "Pending orders: " + shop.getPendingCount());

        System.out.printf(
                "Shop balance: $%.2f%n",
                shop.getBalance() / 100.0);

        System.out.println(
                "Ice cream being prepared: "
                        + shop.hasCurrentIceCream());
    }
}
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
                    break;

                case 6:
                    System.out.println("Remove ingredient - coming soon.");
                    break;

                case 7:
                    if (shop.hasCurrentIceCream()) {
                        System.out.println(shop.getCurrentIceCream());
                    } else {
                        System.out.println("No ice cream being prepared.");
                    }
                    break;

                case 8:
                    shop.serve();
                    break;

                case 9:
                    shop.discardIceCream();
                    System.out.println("Ice cream discarded.");
                    break;

                case 10:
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
        System.out.println("6. Remove last ingredient");
        System.out.println("7. View current ice cream");
        System.out.println("8. Serve customer");
        System.out.println("9. Discard current ice cream");
        System.out.println("10. View shop statistics");
        System.out.println("0. Exit");

        System.out.print("\nEnter your choice: ");
    }

    /**
     * Displays the available ice cream toppings.
     */
    public static void displayToppings() {
        System.out.println("Topping selection - coming soon.");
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
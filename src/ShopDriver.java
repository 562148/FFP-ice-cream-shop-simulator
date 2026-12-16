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

                case 3: {
                    if (shop.hasCurrentIceCream()) {
                        System.out.println("Finish or discard your current ice cream first.");
                        break;
                    }

                    System.out.println("1. Use a cone");
                    System.out.println("2. Use a cup");

                    int subchoice = readInt(scanner);

                    if (subchoice == 1) {
                        shop.startIceCream("Cone");
                        System.out.println("New ice cream started.");
                    } else if (subchoice == 2) {
                        shop.startIceCream("Cup");
                        System.out.println("New ice cream started.");
                    } else {
                        System.out.println("Invalid container selection.");
                    }

                    break;
                }

                case 4: {
                    if (!shop.hasCurrentIceCream()) {
                        System.out.println("Start an ice cream first.");
                        break;
                    }

                    String[] flavors = {
                            "Vanilla",
                            "Chocolate",
                            "Strawberry",
                            "Mint",
                            "Cookies and Cream"
                    };

                    System.out.println("\nAvailable flavors:");

                    for (int i = 0; i < flavors.length; i++) {
                        System.out.println((i + 1) + ". " + flavors[i]);
                    }

                    System.out.print("Select a flavor: ");

                    int flavorChoice = readInt(scanner);

                    if (flavorChoice < 1 || flavorChoice > flavors.length) {
                        System.out.println("Invalid flavor selection.");
                        break;
                    }

                    Scoop scoop = new Scoop(flavors[flavorChoice - 1]);

                    if (shop.addScoop(scoop)) {
                        System.out.println("Scoop successfully added.");
                    }

                    break;
                }

                case 5: {
                    if (!shop.hasCurrentIceCream()) {
                        System.out.println("Start an ice cream first.");
                        break;
                    }

                    if (shop.getCurrentIceCream().getIngredients().isEmpty()) {
                        System.out.println("Add a scoop before adding toppings.");
                        break;
                    }

                    displayToppings();

                    System.out.print("Topping type: ");
                    String type = scanner.nextLine().trim().toLowerCase();

                    if (!type.equals("sauce")
                            && !type.equals("crumble")
                            && !type.equals("candy")) {

                        System.out.println("Invalid topping type.");
                        break;
                    }

                    System.out.print("Topping name: ");
                    String toppingName = scanner.nextLine().trim();

                    if (toppingName.isEmpty()) {
                        System.out.println("Invalid topping name.");
                        break;
                    }

                    System.out.print("Topping weight (grams): ");
                    int weight = readInt(scanner);

                    if (weight <= 0) {
                        System.out.println("Weight must be positive.");
                        break;
                    }

                    Topping topping;


                    // Construct the selected topping.
                    if (type.equals("sauce")) {
                        topping = new Sauce(toppingName, weight);
                    } else if (type.equals("crumble")) {
                        topping = new Crumble(toppingName, weight);
                    } else {
                        topping = new Candy(toppingName, weight);
                    }

                    if (shop.addTopping(topping)) {
                        System.out.println("Topping successfully added.");
                    }

                    break;
                }

                case 6:
                    if (!shop.hasCurrentIceCream()
                            || shop.getCurrentIceCream()
                            .getIngredients().isEmpty()) {

                        System.out.println("No ingredients to view.");

                    } else {
                        System.out.println("Last ingredient: "
                                + shop.getCurrentIceCream()
                                .getIngredients().peek());
                    }
                    break;

                case 7:
                    if (!shop.hasCurrentIceCream()) {
                        System.out.println("No ice cream being prepared.");
                    } else if (shop.getCurrentIceCream()
                            .getIngredients().isEmpty()) {
                        System.out.println("An empty "
                                + shop.getCurrentIceCream().getContainer());
                    } else {
                        System.out.println(shop.getCurrentIceCream());

                        System.out.println("Total weight: "
                                + shop.getCurrentIceCream().getWeight()
                                + " g");

                        System.out.printf("Production cost: $%.2f%n",
                                shop.getCurrentIceCream().getCost() / 100.0);
                    }
                    break;

                case 8:
                    if (!shop.hasCustomers()) {
                        System.out.println("No customers waiting.");
                    } else if (!shop.hasCurrentIceCream()
                            || shop.getCurrentIceCream()
                            .getIngredients().isEmpty()) {
                        System.out.println("No completed ice cream to serve.");
                    } else {
                        shop.serve();
                    }
                    break;

                case 9:
                    if (shop.discardIceCream()) {
                        System.out.println("Ice cream discarded.");
                    } else {
                        System.out.println("No ice cream to discard.");
                    }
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
        System.out.println("6. View last ingredient");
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
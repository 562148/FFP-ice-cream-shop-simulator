import java.util.Random;
/**
 * Represents a customer in the ice cream shop.
 * Stores the customer's name and ice cream order.
 */
public class Customer {

    private final String name;
    private final IceCream order;

    private static final String[] names = {
            "Alex", "Sarah", "John", "Emma",
            "Daniel", "Sophia", "Michael", "Olivia"
    };

    private static final String[] containers = {
            "Cup", "Cone"
    };

    private static final String[] flavorList = {
            "Vanilla", "Chocolate", "Strawberry",
            "Mint", "Cookies and Cream"
    };

    private static final Topping[] toppingList = {
            new Sauce("Chocolate Sauce", 20),
            new Sauce("Caramel", 20),
            new Sauce("Strawberry Sauce", 20),
            new Crumble("Oreo", 15),
            new Crumble("Cookie Crumbs", 15),
            new Candy("Gummy Bears", 10),
            new Candy("M&Ms", 10),
            new Candy("Sprinkles", 5)
    };

    /**
     * Constructs a customer with a randomly selected
     * name and randomly generated ice cream order.
     */
    public Customer() {
        this(new Random());
    }

    /**
     * Constructs a randomized customer using the
     * supplied random number generator.
     *
     * @param random the random number generator
     */
    public Customer(Random random) {
        this(names[random.nextInt(names.length)],
                generateOrder(random));
    }



    /**
     * Constructs a customer with a specified name and order.
     *
     * @param name the customer's name
     * @param order the customer's ice cream order
     * @throws IllegalArgumentException if the name or order is invalid
     */
    public Customer(String name, IceCream order) {

        if (name == null || name.trim().isEmpty()
                || order == null) {
            throw new IllegalArgumentException(
                    "Invalid customer information.");
        }

        this.name = name;
        this.order = order;
    }

    /**
     * Returns the customer's name.
     *
     * @return the customer's name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the customer's ice cream order.
     *
     * @return the customer's order
     */
    public IceCream getOrder() {
        return order;
    }

    /**
     * Returns the total number of scoops and toppings
     * in the customer's order
     *
     * @return number of ingredients in the order
     */
    public int getOrderSize() {
        return order.getIngredients().size();
    }

    /**
     * Displays the customer's name and ice cream order.
     */
    public void printOrder() {
        System.out.println(name + "'s order: " + order);
    }

    /**
     * Generates a randomized ice cream order containing
     * a container, scoops, and optional toppings
     *
     * @param random the random number generator
     * @return a randomly generated ice cream order
     */
    public static IceCream generateOrder(Random random) {

        String container = containers[
                random.nextInt(containers.length)];

        IceCream generatedOrder = new IceCream(container);

        int scoopCount = random.nextInt(3) + 1;

        for (int i = 0; i < scoopCount; i++) {

            String flavor = flavorList[
                    random.nextInt(flavorList.length)];

            generatedOrder.addScoop(new Scoop(flavor));
        }

        int toppingCount = random.nextInt(4);

        for (int i = 0; i < toppingCount; i++) {

            Topping topping = toppingList[
                    random.nextInt(toppingList.length)];

            generatedOrder.addTopping(topping);
        }

        return generatedOrder;
    }
}
/**
 * Represents a customer in the ice cream shop.
 * Stores the customer's name and ice cream order.
 */
public class Customer {

    private final String name;
    private IceCream order;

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
     * Displays the customer's name and ice cream order.
     */
    public void printOrder() {
        System.out.println(name + "'s order: " + order);
    }
}
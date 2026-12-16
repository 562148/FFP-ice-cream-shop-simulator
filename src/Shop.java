import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.LinkedList;

/**
 * Represents an ice cream shop that manages customers,
 * orders, ice cream construction, and finances.
 */
public class Shop {

    private final Queue<Customer> customers = new LinkedList<>();
    private final Queue<IceCream> iceCreams = new LinkedList<>();

    private int balance = 0;
    private IceCream currentIceCream;

    /**
     * Returns the number of customers waiting.
     * @return number of customers in the queue
     */
    public int getCustomerCount() {
        return customers.size();
    }

    /**
     * Returns the number of pending orders.
     * @return number of ice cream orders in the queue
     */
    public int getPendingCount() {
        return iceCreams.size();
    }

    /**
     * Returns the next customer without removing them.
     * @return next customer or null if the queue is empty
     */
    public Customer getNextCustomer() {
        return customers.peek();
    }

    /**
     * Returns the next order without removing it.
     * @return next order or null if the queue is empty
     */
    public IceCream getNextOrder() {
        return iceCreams.peek();
    }

    /**
     * Returns the ice cream currently being constructed.
     * @return current ice cream
     */
    public IceCream getCurrentIceCream() {
        return currentIceCream;
    }

    /**
     * Returns the shop's current balance.
     *
     * @return balance in cents
     */
    public int getBalance() {
        return balance;
    }

    /**
     * Determines whether customers are waiting.
     *
     * @return true if the customer queue is not empty
     */
    public boolean hasCustomers() {
        return !customers.isEmpty();
    }

    /**
     * Determines whether an ice cream is being constructed.
     * @return true if a current ice cream exists
     */
    public boolean hasCurrentIceCream() {
        return currentIceCream != null;
    }

    /**
     * Generates a random customer and adds them
     * and their order to the shop's queues.
     */
    public void addCustomer() {
        addCustomer(new Customer());
    }



    /**
     * Adds a customer and their corresponding order
     * to the shop's queues.
     * @param customer the customer joining the queue
     * @throws IllegalArgumentException if the customer is null
     */
    public void addCustomer(Customer customer) {

        if (customer == null) {
            throw new IllegalArgumentException(
                    "Invalid customer.");
        }

        customers.offer(customer);
        iceCreams.offer(customer.getOrder());
    }

    /**
     * Starts constructing a new ice cream
     * @param container the type of container (cup or cone)
     * @return true if a new ice cream was successfully started
     */
    public boolean startIceCream(String container) {

        if (hasCurrentIceCream()) {
            return false;
        }

        if (!"Cup".equalsIgnoreCase(container)
                && !"Cone".equalsIgnoreCase(container)) {
            return false;
        }

        currentIceCream = new IceCream(container);
        return true;
    }
    /**
     * Discards the ice cream currently being constructed
     * @return true if an ice cream was discarded
     */
    public boolean discardIceCream() {

        if (!hasCurrentIceCream()) {
            return false;
        }

        currentIceCream = null;
        return true;
    }
    /**
     * Adds a scoop to the ice cream currently being constructed
     * @param scoop the scoop to add
     * @return true if the scoop was successfully added
     */
    public boolean addScoop(Scoop scoop) {

        if (!hasCurrentIceCream() || scoop == null) {
            return false;
        }

        int previousSize = currentIceCream.getIngredients().size();

        currentIceCream.addScoop(scoop);
        balance -= scoop.getCost();

        return currentIceCream.getIngredients().size()
                > previousSize;
    }

    /**
     * Serves the current ice cream to the next customer,
     * evaluates order accuracy, and removes the fulfilled order.
     *
     * @return the accuracy rating of the served ice cream
     * @throws NoSuchElementException if no customers are waiting
     * @throws IllegalStateException if no ice cream is ready
     */
    public int serve() {

        if (!hasCustomers()) {
            throw new NoSuchElementException(
                    "No customers to serve.");
        }

        if (!hasCurrentIceCream()
                || currentIceCream.getIngredients().isEmpty()) {
            throw new IllegalStateException(
                    "No completed ice cream to serve.");
        }

        Customer customer = customers.peek();
        IceCream expectedOrder = iceCreams.peek();

        String description = currentIceCream.toString();

        int accuracy = currentIceCream.compare(expectedOrder);
        int sellingPrice = expectedOrder.getCost() * 2;

        int payment = sellingPrice * accuracy / 10;

        balance += payment;

        customers.poll();
        iceCreams.poll();

        currentIceCream = null;

        System.out.println(customer.getName()
                + " was served " + description + ".");

        System.out.println("Accuracy Rating: "
                + accuracy + "/10");
        System.out.printf("Customer Payment: $%.2f%n",
                payment / 100.0);

        System.out.printf("Shop Balance: $%.2f%n",
                balance / 100.0);

        return accuracy;
    }

    /**
     * Adds a topping to the ice cream currently being constructed
     * @param topping the topping to add
     * @return true if the topping was successfully added
     */
    public boolean addTopping(Topping topping) {

        if (!hasCurrentIceCream() || topping == null) {
            return false;
        }

        int previousSize = currentIceCream.getIngredients().size();

        currentIceCream.addTopping(topping);

        if (previousSize > 0) {
            balance -= topping.getCost();
        }

        return currentIceCream.getIngredients().size()
                > previousSize;
    }
}


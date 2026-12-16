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
     *
     * @return number of customers in the queue
     */
    public int getCustomerCount() {
        return customers.size();
    }

    /**
     * Returns the number of pending orders.
     *
     * @return number of ice cream orders in the queue
     */
    public int getPendingCount() {
        return iceCreams.size();
    }

    /**
     * Returns the next customer without removing them.
     *
     * @return next customer or null if the queue is empty
     */
    public Customer getNextCustomer() {
        return customers.peek();
    }

    /**
     * Returns the next order without removing it.
     *
     * @return next order or null if the queue is empty
     */
    public IceCream getNextOrder() {
        return iceCreams.peek();
    }

    /**
     * Returns the ice cream currently being constructed.
     *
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
     *
     * @return true if a current ice cream exists
     */
    public boolean hasCurrentIceCream() {
        return currentIceCream != null;
    }

    /**
     * Adds a customer and their corresponding order
     * to the shop's queues.
     *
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
}


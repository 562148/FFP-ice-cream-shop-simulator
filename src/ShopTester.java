/**
 * Automatically tests the functionality and edge cases
 * of the ice cream shop simulator.
 */
public class ShopTester {

    private static int passed = 0;
    private static int failed = 0;

    /**
     * Runs all automated tests.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {

        System.out.println("=== ICE CREAM SHOP TESTS ===\n");

        testAddCustomer();
        testCustomerQueueFIFO();
        testEmptyQueue();
        testOrderQueue();
        testCustomerValidation();
        testBalance();
        testInitialShopState();
        testIngredientExpenses();

        System.out.println("\n=== TEST RESULTS ===");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Total: " + (passed + failed));
    }

    /**
     * Checks whether a test condition is true and
     * records the result.
     *
     * @param condition condition being tested
     * @param testName description of the test
     */
    private static void check(boolean condition, String testName) {

        if (condition) {
            passed++;
            System.out.println("[PASS] " + testName);
        } else {
            failed++;
            System.out.println("[FAIL] " + testName);
        }
    }

    /**
     * Creates a temporary ice cream order for testing.
     *
     * @return an ice cream object
     */
    private static IceCream createTestOrder() {
        return new IceCream("Cup");
    }

    /**
     * Tests whether a customer and their order
     * are successfully added to the shop.
     */
    public static void testAddCustomer() {

        Shop shop = new Shop();

        Customer customer = new Customer(
                "Alex", createTestOrder());

        shop.addCustomer(customer);

        check(shop.getCustomerCount() == 1,
                "Customer successfully added");

        check(shop.getPendingCount() == 1,
                "Order successfully added");

        check(shop.hasCustomers(),
                "Shop contains customers");
    }

    /**
     * Tests whether the first customer added remains
     * at the front of the queue.
     */
    public static void testCustomerQueueFIFO() {

        Shop shop = new Shop();

        Customer first = new Customer(
                "Alex", createTestOrder());

        Customer second = new Customer(
                "Sarah", createTestOrder());

        Customer third = new Customer(
                "John", createTestOrder());

        shop.addCustomer(first);
        shop.addCustomer(second);
        shop.addCustomer(third);

        check(shop.getNextCustomer() == first,
                "First customer is at the front");

        check(shop.getCustomerCount() == 3,
                "All three customers are in the queue");

        shop.getNextCustomer();

        check(shop.getCustomerCount() == 3,
                "Peeking does not remove a customer");
    }

    /**
     * Tests the behavior of empty customer
     * and order queues.
     */
    public static void testEmptyQueue() {

        Shop shop = new Shop();

        check(shop.getCustomerCount() == 0,
                "Customer queue initially empty");

        check(shop.getPendingCount() == 0,
                "Order queue initially empty");

        check(shop.getNextCustomer() == null,
                "Empty customer queue returns null");

        check(shop.getNextOrder() == null,
                "Empty order queue returns null");

        check(!shop.hasCustomers(),
                "No customers in an empty shop");
    }

    /**
     * Tests whether customers and their orders
     * remain synchronized.
     */
    public static void testOrderQueue() {

        Shop shop = new Shop();

        IceCream firstOrder = createTestOrder();
        IceCream secondOrder = createTestOrder();

        Customer first = new Customer("Alex", firstOrder);
        Customer second = new Customer("Sarah", secondOrder);

        shop.addCustomer(first);
        shop.addCustomer(second);

        check(shop.getNextOrder() == firstOrder,
                "First order is at the front");

        check(shop.getNextCustomer().getOrder()
                        == shop.getNextOrder(),
                "Customer corresponds to correct order");

        check(shop.getCustomerCount()
                        == shop.getPendingCount(),
                "Customer and order queue sizes match");
    }

    /**
     * Tests whether invalid customer information
     * is rejected.
     */
    public static void testCustomerValidation() {

        boolean rejected = false;

        try {
            new Customer("", createTestOrder());
        } catch (IllegalArgumentException e) {
            rejected = true;
        }

        check(rejected, "Empty customer name rejected");

        rejected = false;

        try {
            new Customer("Alex", null);
        } catch (IllegalArgumentException e) {
            rejected = true;
        }

        check(rejected, "Null order rejected");

        Shop shop = new Shop();

        rejected = false;

        try {
            shop.addCustomer(null);
        } catch (IllegalArgumentException e) {
            rejected = true;
        }

        check(rejected, "Null customer rejected");

        check(shop.getCustomerCount() == 0
                        && shop.getPendingCount() == 0,
                "Invalid customer does not modify queues");
    }

    /**
     * Tests the shop's initial balance.
     */
    public static void testBalance() {

        Shop shop = new Shop();

        check(shop.getBalance() == 0,
                "Initial balance is zero");
    }

    /**
     * Tests the shop's initial construction state.
     */
    public static void testInitialShopState() {

        Shop shop = new Shop();

        check(shop.getCurrentIceCream() == null,
                "No initial ice cream");

        check(!shop.hasCurrentIceCream(),
                "No ice cream currently being prepared");
    }


    /**
     * Tests ingredient expenses and financial losses
     * from discarded ice creams.
     */
    public static void testIngredientExpenses() {

        Shop shop = new Shop();

        shop.startIceCream("Cup");

        shop.addScoop(new Scoop("Vanilla"));

        check(shop.getBalance() == -33,
                "Scoop cost deducted");

        shop.addTopping(new Sauce("Caramel", 20));

        check(shop.getBalance() == -37,
                "Topping cost deducted");

        shop.addScoop(new Scoop("Chocolate", 80, 600));

        check(shop.getBalance() == -85,
                "Wasted scoop cost deducted");

        shop.discardIceCream();

        check(shop.getBalance() == -85,
                "Discarding does not double charge");
    }

}
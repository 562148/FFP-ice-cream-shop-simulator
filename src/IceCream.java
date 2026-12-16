import java.util.Stack;

public class IceCream {
    private final String container;
    private final Stack<Ingredient> ingredients = new Stack<>();
    private Scoop topScoop;
    private int weight;
    private int cost;

    /**
     * Constructs a new ice cream with a specific type of container.
     *
     * @param container the type of container the ice cream is in
     */
    public IceCream(String container) {
        this.container = container;
        topScoop = null;
    }

    /**
     * Adds a new scoop of ice cream to the dessert.
     *
     * @param s the scoop to be added
     */
    public void addScoop(Scoop s) {
        if (!ingredients.isEmpty() && s.overMaxWeight(topScoop.getWeight())) {
            System.out.println("The scoop was too heavy! It fell off.");
            return;
        }
        topScoop = s;
        weight += s.getWeight();
        cost += s.getCost();
        ingredients.push(s);
    }

    /**
     * Adds a new topping to the top scoop of ice cream.
     *
     * @param t the topping to be added
     */
    public void addTopping(Topping t) {
        if (ingredients.isEmpty()) {
            System.out.println("There is no scoop to put this topping on!");
            return;
        }
        if (t.overMaxWeight(topScoop.getWeight())) {
            System.out.println("The topping was too heavy! It fell off.");
            return;
        }
        weight += t.getWeight();
        cost += t.getCost();
        ingredients.push(t);
    }

    /**
     * Returns a copy of the ingredient stack.
     *
     * @return a defensive copy of the ingredients
     */
    public Stack<Ingredient> getIngredients() {

        Stack<Ingredient> copy = new Stack<>();

        copy.addAll(ingredients);

        return copy;
    }

    /**
     * @return the type of container storing the ice cream
     */
    public String getContainer() {return container;}

    /**
     * @return the total weight of the dessert in grams
     */
    public int getWeight() {return weight;}

    /**
     * @return the total cost of the dessert in cents
     */
    public int getCost() {return cost;}

    /**
     * @return a string describing the dessert
     */
    /**
     * Returns a description of the ice cream and
     * its ingredients without modifying the stack.
     *
     * @return a description of the ice cream
     */
    @Override
    public String toString() {

        if (ingredients.isEmpty()) {
            return "an empty " + container;
        }

        String result = "a " + container + " with ";

        for (int i = 0; i < ingredients.size(); i++) {

            result += ingredients.get(i);

            if (i < ingredients.size() - 1) {
                result += ", ";
            }
        }

        return result;
    }

    /**
     * Returns how close this ice cream is to a customer's
     * order on a 1-10 scale.
     *
     * @param expected the customer's ordered ice cream
     * @return an integer representing the similarity between this and the order
     */
    /**
     * Compares this ice cream against a customer's order
     * without modifying either ice cream.
     *
     * @param expected the customer's requested order
     * @return an accuracy rating from 1 to 10
     */
    public int compare(IceCream expected) {

        if (expected == null) {
            return 1;
        }

        int total = Math.max(
                ingredients.size(),
                expected.ingredients.size()) + 1;

        int matches = 0;

        if (container.equalsIgnoreCase(expected.container)) {
            matches++;
        }

        int limit = Math.min(
                ingredients.size(),
                expected.ingredients.size());

        for (int i = 0; i < limit; i++) {

            if (ingredients.get(i).compare(
                    expected.ingredients.get(i))) {

                matches++;
            }
        }

        return 1 + (9 * matches / total);
    }
}

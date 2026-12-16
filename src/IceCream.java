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
        System.out.println("The scoop was successfully added.");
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
        System.out.println("The topping was successfully added.");
    }

    /**
     * @return a stack containing each scoop and topping in the dessert
     */
    public Stack<Ingredient> getIngredients() {return ingredients;}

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
    public String toString() {
        String string = "a " + container + " with ";
        Stack<Ingredient> temp = new Stack<>();
        int size = ingredients.size();

        for (int i = 0; i < size; i++) {
            temp.push(ingredients.pop());
        }
        for (int i = 0; i < size - 1; i++) {
            string += ingredients.push(temp.pop()) + ", ";
        }
        string += "and " + ingredients.push(temp.pop());

        return string;
    }

    /**
     * Returns how close this ice cream is to a customer's
     * order on a 1-10 scale.
     *
     * @param expected the customer's ordered ice cream
     * @return an integer representing the similarity between this and the order
     */
    public int compare(IceCream expected) {
        Stack<Ingredient> compare = expected.getIngredients();
        Stack<Ingredient> temp = new Stack<>();
        int maxScore = ingredients.size() + compare.size() + 1;
        double score = 0;

        while (true) {
            if (ingredients.peek().getMaxWeight() == 0 && compare.peek().getMaxWeight() != 0) {
                    compare.pop();
            } else if (compare.peek().getMaxWeight() == 0 && ingredients.peek().getMaxWeight() != 0) {
                    ingredients.pop();
            } else if (temp.push(ingredients.pop()).compare(compare.pop())) {
                score += 2;
            }
            if (ingredients.isEmpty() || compare.isEmpty()) {
                return (int) (score / maxScore * 10 + 1);
            }
        }
    }
}

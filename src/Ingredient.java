/**
 * Represents an ingredient used to construct an ice cream.
 * Stores its name, weight, maximum weight, and cost.
 * Serves as the superclass for scoops and toppings.
 */

public abstract class Ingredient implements Weighable {
    private final String name;
    private final int weight;
    private final int maxWeight;
    private final int costPerGram;

    /**
     * Constructs an ingredient with its weight and cost information.
     *
     * @param name the name of the ingredient
     * @param weight the weight in grams
     * @param maxWeight the maximum allowed weight in grams
     * @param costPerGram the cost per gram in cents
     * @throws IllegalArgumentException if the information is invalid
     */
    public Ingredient(String name, int weight, int maxWeight, int costPerGram) {
        if (name == null || name.trim().isEmpty() || weight <= 0 || maxWeight <= 0 || costPerGram < 0) {
            throw new IllegalArgumentException("Invalid ingredient information.");
        }

        this.name = name;
        this.weight = weight;
        this.maxWeight = maxWeight;
        this.costPerGram = costPerGram;
    }

    /**
     * @return the name of the ingredient
     */
    public String getName() {return name;}

    /**
     * @return the weight of the ingredient in grams
     */
    public int getWeight() {return weight;}

    /**
     * @return the weight at which the ingredient falls off of the stack
     */
    public int getMaxWeight() {return maxWeight;}

    /**
     * @return the cost of one gram of the ingredient in cents
     */
    public int getCostPerGram() {return costPerGram;}

    /**
     * @return the cost of the set amount of the ingredient in cents
     */
    public int getCost() {return costPerGram * weight;}
}

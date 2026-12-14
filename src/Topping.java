/**
 * Represents a topping or scoop used to construct
 * an ice cream.
 */
public abstract class Topping implements Weighable {

    private final String name;
    private final int weight;
    private final int maxWeight;
    private final int costPerGram;

    /**
     * Constructs a topping with its weight and cost information.
     *
     * @param name the name of the topping
     * @param weight the weight in grams
     * @param maxWeight the maximum allowed weight in grams
     * @param costPerGram the cost per gram in cents
     * @throws IllegalArgumentException if the information is invalid
     */
    public Topping(String name, int weight, int maxWeight, int costPerGram) {

        if (name == null || name.trim().isEmpty() || weight <= 0 || maxWeight <= 0 || costPerGram < 0) {
            throw new IllegalArgumentException("Invalid topping information.");
        }

        this.name = name;
        this.weight = weight;
        this.maxWeight = maxWeight;
        this.costPerGram = costPerGram;
    }

    /**
     * @return the name of the topping
     */
    public String getName() {
        return name;
    }

    /**
     * @return the weight of the topping in grams
     */
    @Override
    public int getWeight() {
        return weight;
    }

    /**
     * @return the total cost of the topping in cents
     */
    @Override
    public int getCost() {
        return weight * costPerGram;
    }

    /**
     * @return the maximum allowed weight in grams
     */
    @Override
    public int getMaxWeight() {
        return maxWeight;
    }

    /**
     * @return true if the topping exceeds its weight limit
     */
    @Override
    public boolean overMaxWeight() {
        return weight > maxWeight;
    }

    /**
     * @return the cost per gram in cents
     */
    public int getCostPerGram() {
        return costPerGram;
    }

    /**
     * @return a string describing the topping and its weight
     */
    @Override
    public String toString() {
        return name + " (" + weight + " g)";
    }
}
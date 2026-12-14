/**
 * Represents a topping or scoop used to construct
 * an ice cream.
 */
public abstract class Topping extends Ingredient {
    /**
     * Constructs a topping with its weight and cost information.
     *
     * @param name the name of the topping
     * @param weight the weight in grams
     * @param maxWeight the maximum allowed weight in grams
     * @param costPerGram the cost per gram in cents
     */
    public Topping(String name, int weight, int maxWeight, int costPerGram) {

        super(name, weight, maxWeight, costPerGram);
    }

    /**
     * @return true if the topping exceeds its weight limit
     */
    public boolean overMaxWeight() {
        return super.getWeight() > super.getMaxWeight();
    }

    /**
     * @return a string describing the topping and its weight
     */
    @Override
    public String toString() {
        return super.getName() + " (" + super.getWeight() + " g)";
    }
}
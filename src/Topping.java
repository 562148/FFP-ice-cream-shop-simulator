/**
 * Represents a topping used to construct an ice cream.
 * Serves as the superclass for different types of toppings.
 */
public abstract class Topping extends Ingredient {
    /**
     * Constructs a topping with its weight and cost information.
     *
     * @param name the name of the topping
     * @param weight the weight in grams
     * @param maxWeight the maximum allowed weight in grams
     * @param costPerKilo the cost per kilogram in cents
     */
    public Topping(String name, int weight, int maxWeight, int costPerKilo) {

        super(name, weight, maxWeight, costPerKilo);
    }

    /**
     * Determines whether the topping exceeds its weight limit
     * or the weight of the supporting scoop.
     *
     * @param supportWeight the weight of the supporting scoop
     * @return true if either weight limit is exceeded
     */
    @Override
    public boolean overMaxWeight(int supportWeight) {
        return getWeight() > getMaxWeight() || getWeight() > supportWeight;
    }

    /**
     * @return a string describing the topping and its weight
     */
    @Override
    public String toString() {
        return super.getName() + " (" + super.getWeight() + " g)";
    }
}
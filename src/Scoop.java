/**
 * Represents a scoop of ice cream.
 */
public class Scoop extends Ingredient {

    /**
     * Constructs a scoop of ice cream.
     *
     * @param name flavor of the scoop
     * @param weight weight in grams
     * @param costPerKilo cost per kilogram in cents
     */
    public Scoop(String name, int weight, int costPerKilo) {
        super(name, weight, 0, costPerKilo);
    }

    /**
     * Constructs a scoop of ice cream with default cost
     * per kilogram.
     *
     * @param name flavor of the scoop
     * @param weight weight in grams
     */
    public Scoop(String name, int weight) {
        super(name, weight, 0, 600);
    }

    /**
     * Returns whether the scoop weighs more than the scoop
     * below it.
     *
     * @param supportWeight the weight of the supporting scoop
     * @return true if the supporting scoop's weight is exceeded
     */
    public boolean overMaxWeight(int supportWeight) {
        return super.getWeight() > supportWeight;
    }

    /**
     * @return a string describing the scoop and its weight
     */
    public String toString() {
        return "a scoop of " + super.getName() + " (" + super.getWeight() + " g)";
    }
}
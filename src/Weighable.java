/**
 * Represents an ingredient that has a weight,
 * maximum weight, and cost
 */
public interface Weighable {
    /**
     * @return the weight of the ingredient in grams
     */
    int getWeight();

    /**
     * @return the maximum allowed weight in grams
     */
    int getMaxWeight();

    /**
     * @return the cost of a kilogram of the ingredient
     */
    int getCostPerKilo();

    /**
     * @return the total cost of the ingredient in cents
     */
    int getCost();

    /**
     * @param supportWeight the weight of the scoop below the ingredient
     * @return true if the ingredient exceeds its weight limit
     */
    boolean overMaxWeight(int supportWeight);
}
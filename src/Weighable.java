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
     * @return the total cost of the ingredient in cents
     */
    int getCost();

    /**
     * @return true if the ingredient exceeds its weight limit
     */
    boolean overMaxWeight();
}
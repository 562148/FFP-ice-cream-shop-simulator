/**
 * Represents a scoop of ice cream.
 */
public class Scoop extends Ingredient {

    /**
     * Constructs a scoop of ice cream.
     *
     * @param name flavor of the scoop
     * @param weight weight in grams
     * @param maxWeight maximum allowed weight
     * @param costPerGram cost per gram in cents
     */
    public Scoop(String name, int weight, int maxWeight, int costPerGram)
    {
        super(name, weight, maxWeight, costPerGram);
    }

    public boolean overMaxWeight(int supportWeight) {
        // implement later
        return true;
    }
}
public abstract class Ingredient implements Weighable {
    private String name;
    private int weight;
    private int maxWeight;
    private int costPerGram;

    public String getName() {return name;}
    public int getWeight() {return weight;}
    public int getMaxWeight() {return maxWeight;}
    public int getCostPerGram() {return costPerGram;}
    public int getCost() {return costPerGram * weight;}
}

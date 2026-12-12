
public class CargoInventory {

    // Attributes
    private int maxLoad;
    private int currentWeight;

    public MarineWildLife[] caughtFish;

    // Constructor
    public CargoInventory(int maxLoad) {
        this.maxLoad = maxLoad;
        this.currentWeight = 0;
        this.caughtFish = new MarineWildLife[10]; /* why should we intailize in construtor the caughtfish, while the weight is zero??*/
    }

    // Add a fish to the inventory
    public boolean addfish(MarineWildLife fish) {

        if (fish == null || isOverloaded()) {
            return false;
        }

        if (currentWeight + fish.weight > maxLoad) {
            return false;
        }

        for (int i = 0; i < caughtFish.length; i++) {
            if (caughtFish[i] == null) {
                caughtFish[i] = fish;
                currentWeight += fish.weight;
                return true;
            }
        }

        return false;
    }

    // Remove a fish from the inventory
    public boolean removefish(MarineWildLife fish) {

        for (int i = 0; i < caughtFish.length; i++) {

            if (caughtFish[i] == fish) {
                currentWeight -= fish.weight;
                caughtFish[i] = null;
                return true;
            }
        }

        return false;
    }

    // Get current cargo weight
    public int getCurrentWeight() {
        return currentWeight;
    }

    // Check if cargo is overloaded
    public boolean isOverloaded() {
        return currentWeight > maxLoad;
    }

    // Upgrade cargo capacity
    public void upgradeCargo() {
        maxLoad += 10;
    }
}

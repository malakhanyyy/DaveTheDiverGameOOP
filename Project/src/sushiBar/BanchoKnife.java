package SushiBar;
public class BanchoKnife {
    private double increasedspeed;
    public double updateCost;

    public BanchoKnife(double increasedspeed,double updateCost){
        this.increasedspeed=increasedspeed;
        this.updateCost=updateCost;
    }

    public void setIncreasedspeed(double amount) {
        this.increasedspeed *= amount;
    }
}
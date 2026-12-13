package sushiBar;
public class BanchoKnife {
    private double increasedSpeed;
    public double updateCost;

    public BanchoKnife(double increasedSpeed,double updateCost){
        this.increasedSpeed=increasedSpeed;
        this.updateCost=updateCost;
    }

    public double getIncreasedSpeed() {
        return increasedSpeed;
    }

    public double getUpdateCost() {
        return updateCost;
    }

    public void addIncreasedSpeed(double amount) {
        if (amount>0)
            this.increasedSpeed += amount;}

    public void setUpdateCost(double factor) {
        if (factor>0)
            this.updateCost *=factor ;
    }
}
}
package sushiBar;
public class Banchochef {
    private double preparationSpeed;

    public Banchochef(double preparationSpeed){
        this.preparationSpeed=preparationSpeed;
    }

    public double getPreparationSpeed() {
        return preparationSpeed;
    }

    public boolean completeOrder(){return false;}// still not completed

    public Dish prepareDish(Dish dish, StockInventory inventory ){
        if (dish==null|| inventory==null)
            return null; //if there is no fish
    // if inventory has enough fish
        else
        {   dish.isPrepare(true);
            return dish;
        }
    }

    public  void updateKnife(BanchoKnife knife){
        double amount= 1.5; // amount of increased speed
        knife.addIncreasedSpeed(amount);
        knife.updateCost*=1.5;
    }
}
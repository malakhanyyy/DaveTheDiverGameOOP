package SushiBar;
public class Banchochef {
    private double preparationSpeed;

    public Banchochef(double preparationSpeed){
        this.preparationSpeed=preparationSpeed;
    }
    public boolean completeOrder(){}// still not completed
    public prepareDish( Dish dish,  StockInventory inventory ){
        if (dish==null|| inventory==null)
            return null; //if there is no fish
    // if inventory has enough fish
        else
        {   Dish.isprepared(true);
            return dish;
        }
    }

    public  void updateKnife(BanchoKnife){
        double amount= 1.5; // amount of increased speed
        BanchoKnife.setIncreasedspeed(amount);
        BanchoKnife.updateCost*=1.5;
    }
}
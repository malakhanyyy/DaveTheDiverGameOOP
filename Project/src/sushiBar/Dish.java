package sushiBar;
public class Dish {
    final private String name;
    final public double price;
    //final public String requirefish;
    final  public int requiredQuantity;
    private boolean isPrepared;

    public Dish(String name, double price,/*String requirefish*/, int requiredQuantity,boolean isprepared) {
        this.name = name;
        this.price = price;
        //this.requirefish=requirefish;
        this.requiredQuantity=requiredQuantity;
        this. isPrepared = false;
    }
    public Dish(String name,double price){
        this(name,price,0,false);
    }
    public boolean isPrepare(boolean isPrepared ){

        this.isPrepared = isPrepared;
        return this.isPrepared;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getRequiredQuantity() {
        return requiredQuantity;
    }


}
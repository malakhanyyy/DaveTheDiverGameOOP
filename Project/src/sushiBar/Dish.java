package SushiBar;
public class Dish {
    final private String name;
    final public double price;
    final public String requirefish;
    final  public int requiredQuantity;
    private boolean isPrepared;

    public Dish(String name, double price,String requirefish, int requiredQuantity,boolean isprepared) {
        this.name = name;
        this.price = price;
        this.requirefish=requirefish;
        this.requiredQuantity=requiredQuantity;
        this. isPrepared = false;
    }
    public boolean isPrepare(boolean isPrepared ){

        this.isPrepared = isPrepare;
        return isPrepared
    }
    public String getname(){
        return name;
    }
    public double getprice(){
        return price
    }

}
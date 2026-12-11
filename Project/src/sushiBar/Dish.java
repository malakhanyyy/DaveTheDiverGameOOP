package SushiBar;
public class Dish {
    final private String name;
    final public double price;

    public Dish(String name, double price) {
        this.name = name;
        this.price = price;
    }
    public void prepare(){}
    public String getname(){
        return name;
    }
    public double getprice(){
        return price
    }

}
package SushiBar;
public class Menu {
    public Dish[] availablerecipe;
    private int counter;// how many availaberecipe is added
    private Dish defaultDish;

    public Menu(){
        this.availablerecipe= new Dish[1];
        this.counter=0;
        this.defaultDish=new Dish("seaweed salad",5.00);
    }

    public Dish getDefaultDish() {
        return defaultDish;
    }

    public void addRecipit (String name, double price)// search for the availaberecipit
    {
        if(counter==availablerecipe.length)
            expandArray();
        availablerecipe[counter]=new Dish(name,price);
        counter++;

    }
    public void expandArray()//update the size of array if it reaches the max size
    {
        Dish[] newArray= new Dish[availablerecipe.length*2];
        for (i=0;i<availablerecipe.length;i++)
            newArray[i]=availablerecipe[i];
        availablerecipe=newArray;
    }
    public void removeRecipe()//missing
    {
        if (name== null)
            return null;

    }
    public getavailabledish(){
        if (name== null)
            return defaultDish;
        else
        return availablerecipe;
    }
}
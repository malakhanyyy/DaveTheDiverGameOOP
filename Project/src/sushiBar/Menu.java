package sushiBar;
public class Menu {
    public Dish[] availablerecipe;
    private int counter;// how many availaberecipe is added
    private final Dish defaultDish;

    public Menu(){
        this.availablerecipe= new Dish[1];
        this.counter=0;
        this.defaultDish=new Dish("seaweed salad",5.00, 0, true);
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
        for ( int i=0;i<availablerecipe.length;i++)
            newArray[i]=availablerecipe[i];
        availablerecipe=newArray;
    }
    public boolean removeRecipe( String name)//missing
    {
        if (name == null)
            return false;

        else
            return true;
    }

    public Dish[] AvailableDishes(String name){
        if (name== null || counter==0)
            return new Dish[]{defaultDish};
        else
        { Dish[] activeDishes = new Dish[counter];
            for (int i = 0; i < counter; i++) {
            activeDishes[i] = availablerecipe[i];
        }
        return activeDishes;}
    }
}
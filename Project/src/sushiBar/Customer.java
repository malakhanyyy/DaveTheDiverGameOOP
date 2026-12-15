package sushiBar;
import java.util.Random;

public class Customer {
    private int Clientpatient;
    private int customerID;
    private int clientseatno;
    final private String name;
    private boolean paid;
    private final Random random = new Random();

    public Customer(int Clientpatient, int customerID,int clientseatno, String name){
        this.Clientpatient=Clientpatient;
        this.customerID=customerID;
        this.clientseatno=clientseatno;
        this.name=name;
        this.paid=false;
    }
    public Dish order (Menu menu){
        if ( menu==null)
            return null;
        Dish[] available = menu.AvailableDishes(name);

        {if(available == null || available.length == 0)
            return null;}
        int randomIndex = random.nextInt(available.length);
        return available[randomIndex];//AI
    }
    public void pay( double amount, Revenue revenue){
        if (!paid&& amount>0){
            revenue.updateBalance(amount);
        paid= true;
        }
    }
    public void leave(){
        this.clientseatno=-1;// not sure but to make the place empty
    }

    public double decreasePatience (int amount){
        this.Clientpatient -=amount;
        return this.Clientpatient;
    }

    public int getClientseatno() {
        return clientseatno;
    }

    public String getName() {
        return name;
    }

    public int getCustomerID() {
        return customerID;
    }

    public boolean isPaid() {
        return paid;
    }

    public int getClientpatient() {
        return Clientpatient;
    }

    public void eat(Dish dish){
        if (dish != null && dish.isPrepare(false)) {
            this.paid = false;
    }// don't know
}}
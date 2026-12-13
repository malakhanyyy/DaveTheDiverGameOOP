package SushiBar;
import java.util.Random;

public class Customer {
    private int Clientpatient;
    private int customerID;
    private int clientseatno;
    final private String name;
    private boolean paid;

    public Customer(int Clientpatient, int customerID,int clientseatno, String name){
        this.Clientpatient=Clientpatient;
        this.customerID=customerID;
        this.clientseatno=clientseatno;
        this.name=name;
        this.paid=false;
    }
    public order(Menu menu){
        if ( menu.getavailabledish==null|| menu.getavailabledish.length ==0)
            return null;
        else
        {int randomIndex= new Random().nextInt(dish.length);
            return dish[randomIndex];}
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

    public void decreasePatient(int amount){
        this.Clientpatient= this.Clientpatient-amount;
        return Clientpatient;
    }

    public int getClientseatno() {
        return clientseatno;
    }

    public String getName() {
        return name;
    }

    public void eat(){}// don't know
}
package SushiBar;

public class SushiBar {
    final private int seats;
    private int rushHour; // not used
    public static int rating;
    public Menu[] menu;
    public Customer[] customer;
    public Banchochef[] banchochef=new Banchochef[1];
    public Revenue revenue;
    public boolean isopen;
    private double totalExpences;

    public SushiBar(Menu menu[], int rating,int seats, Banchochef[] banchochef,Revenue revenur, StockInventory inventory) {
        this.menu=menu;
        this.rating=rating;
        this.seats=seats;
        this.customer=new Customer[seats];
        this.banchochef=banchochef;
        this.revenue=revenue;
        this.inventory=inventory;
        this.isopen=false;
        this.totalExpences=0.0;

    }
    public void open(){
        this.isopen=true;
    }
    public void close(){
        this.isopen=false;
        // will we consider that there will be customers after closing time
        for (customer[i] !=null)
        { if (customer[i] != null)
            customer[i].leave();}
    }

    public double calculateprofite(double cost){
    this.totalExpences+= cost;
    return revenue.calculateRevenue(Revenue.Balance, totalExpences);
    }
}

    public void manageCustomer(Customers customer) {
        if (!isOpen || customer == null) {
            return null ;
        }

        //  Seat the customer
        if (customer.getClientSeatNo() < 0 && !seatCustomer(customer)) {
            return null ; // no empty seats
        }

        //  order a dish
        Dish orderedDish = customer.order(menu);
        if (orderedDish == null ) {
            customer.decreasePatience(1);
            if (customer.getClientPatience() == 0) {
               Customer.leave();
            }
            return null;
        }

        // preparesthe dish
        Dish preparedDish = chefs[0].prepareDish(orderedDish, inventory);

        //  eat, pay, and leave
        if (preparedDish != null && preparedDish.isPrepared()) {
            customer.eat(preparedDish);
            customer.pay(preparedDish.getPrice(), revenue);
            this rating += 1; // rating increase
            Customer.leave();
        } else {
            // Out of stock
            customer.decreasePatience(2);
            if (customer.getClientPatience() == 0) {
                this.rating -= 1;
                Customer.leave();
            }
        }
    }
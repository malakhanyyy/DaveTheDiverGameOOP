package sushiBar;

public class SushiBar {
    final private int seats;
    private int rushHour; // not used
    public  int rating;
    public Menu[] menu;
    public Customer[] customer;
    public Banchochef[] banchochef=new Banchochef[1];
    public Revenue revenue;
    public StockInventory inventory;
    public boolean isopen;
    private double totalExpences;

    public SushiBar(Menu [] menu, int rating,int seats, Banchochef[] banchochef,Revenue revenue, StockInventory inventory) {
        this.menu=menu;
        this.rating =rating;
        this.seats=seats;
        this.customer=new Customer[seats];
        this.banchochef=banchochef;
        this.revenue= revenue;
        this.inventory=inventory;
        this.isopen=false;
        this.totalExpences=0.0;
        this.rushHour=0;

    }

    public int getRushHour() {
        return rushHour;
    }

    public int getSeats() {
        return seats;
    }

    public double getTotalExpences() {
        return totalExpences;
    }

    public void open(){
        this.isopen=true;
    }
    public void close(){
        this.isopen=false;
        // will we consider that there will be customers after closing time
        for ( int i=0; i< customer.length;i++)
        { if (customer[i] != null){
            customer[i].leave();
            customer[i]=null;
        }

        }
    }

    public double calculateprofite(double cost, double totalExpences){
    this.totalExpences+= cost;
    return revenue.calculateRevenue(Revenue.totalEarning, totalExpences);
    }
    public boolean seatCustomer(Customer c) {
        if (c == null) {
            return false;
        }
        for (int i = 0; i < customer.length; i++) {
            if (customer[i] == null) {
                customer[i] = c;
                return true;
            }
        }
        return false;
    }


    /*public void manageCustomer(Customer customer) {
        if (this.isopen ==false  || customer == null) {
            return ;
        }

        //  Seat the customer
        if (Customer.getClientseatno() < 0 && !seatCustomer(customer)) {
            return ; // no empty seats
        }

        //  order a dish

        Dish orderedDish = Customer.order(menu);
        if (orderedDish == null ) {
            Customer.decreasePatient(1);
            if (Customer. getClientpatient() <= 0) {
                Customer.leave();
            }
            return ;
        }
        Banchochef banchochef1= new Banchochef(5);

        // preparethe dish
        //ish preparedDish = banchochef1.prepareDish(orderedDish, inventory);

        //  eat, pay, and leave
        if (preparedDish != null && preparedDish.isPrepared()) {
            Customer.eat(preparedDish);
            Customer.pay(preparedDish.getPrice(), this. revenue);
            this.rating += 1; // rating increase
            Customer.leave();
        } else {
            // Out of stock
            Customer.decreasePatient(2);
            if (Customer.getClientPatience() <= 0) {
                this.rating -= 1;
                Customer.leave();
            }
        }*/
    }

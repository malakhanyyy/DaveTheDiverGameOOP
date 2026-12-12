
public class Dave {

    // Attributes
    private int swimmingSpeed;
    private int movementSpeed;

    // Methods
    public void recieveDamage(int amount) {

    }

    public void move() {

    }

    public void swim() {

    }

    public void exitOcean() {

    }

    public void fireHarpoon() {

    }

    public void exitRestaurant() {

    }

    public void serveDish(Dish dish, Customers customer) {
        if (dish == null || customer == null) {
            return;
        }

        if (customer.order().equals(dish)) {
            customer.receiveDish(dish);
        }
    }
}


public abstract class Weapon {

    protected String name;
    protected int level;

    public Weapon(String name, int level) {
        this.name = name;
        this.level = level;
    }

   /* public boolean canCatch(MarineCreature fish) {
        return name.equals(fish.canCatchWeapon); /*added canCatchWeapon*/
    }

  /*  public void use(MarineCreature fish, StockInventory inventory) {

        if (canCatch(fish)) {

            fish.recievedDamage(); /*should be public. I think it is better to kill it 3la tool*/

           // String[] fishNames = {fish.name};  /*fish name should be public*/
            //int[] fishQuantities = {1};

         /*   inventory.addFish(fishNames, fishQuantities);

            System.out.println("Fish caught and added to inventory!");

        } else {
            System.out.println("Wrong weapon!");
        }
    }*/
}

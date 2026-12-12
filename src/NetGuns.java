
public class NetGuns extends Weapon {

    public NetGuns() {
        super("Net Gun", 1);
    }

    @Override
    public void attack(MarineWildLife fish) {

        if (name.equals(fish.canCatchWeapon) {

            fish.receivedDamage();

            System.out.println("Fish caught using Net Gun!");

        } else {
            System.out.println("Net Gun cannot catch this fish!");
        }
    }
}


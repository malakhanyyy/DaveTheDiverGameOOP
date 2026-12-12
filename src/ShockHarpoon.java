
public class ShockHarpoon extends Weapon {

    public ShockHarpoon() {
        super("Shock Harpoon", 3);
    }

    @Override
    public void attack(MarineWildLife fish) {

        if (name.equals(fish.canCatchWeapon) {

            fish.receivedDamage();

            System.out.println("Fish caught using Shock Harpoon!");

        }
        else {
            System.out.println("Shock Harpoon cannot catch this fish!");
        }
    }
}

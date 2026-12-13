package diving;

public class DivingSuit {
    private final int movementSpeed;
    private int tier;
    private int cargoWeightLimit;
    int minTier=1;
    int maxTier=4;
    private OxygenTank oxygenTank;




    public DivingSuit(int movementSpeed, int tier,OxygenTank oxygenTank)
    {
        this.movementSpeed=movementSpeed;
        this.tier=tier;
        this.oxygenTank=oxygenTank;
    }

    public void upgradeSuit(int newTier)
    {
             if (newTier>tier&&newTier>minTier&&newTier<maxTier) {
                 tier = newTier;
             }
    }

    public void setCargoWeightLimit(int tier)
    {
        if (tier==1) {
            cargoWeightLimit  =13;
        }
        else if (tier==2) {
            cargoWeightLimit = 19;
        }
         else if (tier==3) {
            cargoWeightLimit = 28;
        }

         else {
            cargoWeightLimit = 41;
        }

    }
    public int getCargoWeightLimit()
    {

      return cargoWeightLimit;
    }

    public int getMOVEMENT_SPEED()
    {
        return movementSpeed;
    }

    public int getTier(){
        return tier;

    }

    public OxygenTank getOxygenTank() {
        return oxygenTank;
    }
}

package diving;

public class OxygenTank {

    private int oxygenConsumingRate=1;
    private int maxOxygen;
    public int currentOxygenLevel;
    private final int gainedOxygen;

public OxygenTank(int oxygenConsumingRate, int maxOxygen,
                  int currentOxygenLevel, int gainedOxygen)
{
    this.oxygenConsumingRate=oxygenConsumingRate;
    this.maxOxygen=maxOxygen;
    this.currentOxygenLevel=currentOxygenLevel;
    this.gainedOxygen=gainedOxygen;
}

    public void refill() {
        currentOxygenLevel = maxOxygen;
    }

    public void setOxygen(int level)
    {
        if (level>maxOxygen)
        {
            currentOxygenLevel=maxOxygen;
        }
        else if(level<0)
        {
            currentOxygenLevel=0;
        }
        else
        {
            currentOxygenLevel=level;
        }
    }

public int getOxygen()
{
    return currentOxygenLevel;
}
public void consumeOxygen(int amount)
{
    currentOxygenLevel=currentOxygenLevel-(amount*oxygenConsumingRate);

    if(currentOxygenLevel<0)
    {
        currentOxygenLevel=0;
    }
}

public void updateOxygenCapacity()
{

    maxOxygen+=gainedOxygen;
}


}

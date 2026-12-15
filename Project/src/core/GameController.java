package core;

//import ocean.Ocean;
import diving.DivingSuit;
import diving.OxygenTank;
import sushiBar.SushiBar;
import sushiBar.Dish;
import sushiBar.Menu;


public class GameController {
    private final int seatsCount=3;
    private final int rushHourSeconds=90;

    private final int revenueGoal;
    //private Ocean ocean;
    private SushiBar sushiBar1;
    private Dish  Dish1;
    private Menu Menu1;
    public DivingSuit suit;
    //private Dave dave;
    private DayNightCycle cycle;
    private OxygenTank tank;

public GameController(int revenueGoal)
{
    this.revenueGoal=revenueGoal;
    //this.ocean=new Ocean();
    this.sushiBar1=new SushiBar();
    this.Dish1=new Dish();
    this.Menu1=new Menu();
    this.suit=new DivingSuit();
    //this.dave=new Dave();
    this.cycle=new DayNightCycle(int currentDay,double timeRemaining,boolean isMorning);
    this.tank= new OxygenTank(int oxygenConsumingRate,int maxOxygen,int currentOxygenLevel);

}
public void startGame()
{
tank.refill();
cycle.startDayPhase();
}
public void advanceCycle()
{
    //lets time=timeRemaining so timeRemaining=0, which advances the cycle
    cycle.updateTimer(cycle.getTimeRemaining());
}
public boolean checkEndGame(int currentOxygen)
  {
   return currentOxygen<=0;
    }


public boolean checkWinCondition(double totalRevenue)
{
return cycle.isFinished()&&totalRevenue>=revenueGoal;
}

    //public Ocean getOcean() {
     //   return ocean;
    //}

    public int getRevenueGoal() {
        return revenueGoal;
    }

    public SushiBar getBar() {
        return bar;
    }

    public Dave getDave() {
        return dave;
    }

    public DivingSuit getSuit() {
        return suit;
    }

    public DayNightCycle getCycle() {
        return cycle;
    }


}

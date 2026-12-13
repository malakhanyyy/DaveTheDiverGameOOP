package core;

import ocean.Ocean;
import diving.DivingSuit;
import diving.OxygenTank;
import restaurant.SushiBar;
import restaurant.Dish;
import restaurant.Menu;


public class GameController {
    private final int seatsCount=3;
    private final int rushHourSeconds=90;

    private final int revenueGoal;
    private Ocean ocean;
    private SushiBar bar;
    private Dish  dish;
    private Menu menu;
    public DivingSuit suit;
    private Dave dave;
    private DayNightCycle cycle;
    private OxygenTank tank;

public GameController(int revenueGoal)
{
    this.revenueGoal=revenueGoal;
    this.ocean=new Ocean();
    this.bar=new SushiBar();
    this.dish=new Dish();
    this.menu=new Menu();
    this.suit=new DivingSuit();
    this.dave=new Dave();
    this.cycle=new DayNightCycle();
    this.tank= new OxygenTank();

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

    public Ocean getOcean() {
        return ocean;
    }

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

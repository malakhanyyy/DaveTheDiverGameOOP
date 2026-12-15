package core;

public class DayNightCycle {
    public final int totalDays=3;
    private final int dayDurationSeconds = 120;
    private final int nightDurationSeconds = 90;

    private int currentDay;
    private double timeRemaining;
    private boolean isMorning;


    public DayNightCycle(int currentDay,double timeRemaining,boolean isMorning)
    {
      this.currentDay=currentDay;
      this.timeRemaining=timeRemaining;
      this.isMorning=isMorning;
    }

    public boolean isFinished()
    {
        return currentDay>totalDays;
    }


    public void startDayPhase() {
            isMorning = true;
            timeRemaining = dayDurationSeconds;
                                }

    public void startNightPhase() {
      isMorning=false;
      timeRemaining=nightDurationSeconds;
    }

    public void updateTimer (double time)
    {
        if(isFinished()||time<=0)
        {
            return;
        }
        timeRemaining-=time;

        if(timeRemaining>0)
        {
            return;
        }

        if(isMorning)
        {
            startNightPhase();
        }
        else {
            currentDay++;
            if (!isFinished()) {
                startDayPhase();
            } else {
                timeRemaining = 0;
            }
        }

    }

    public int getCurrentDay() {
        return currentDay;
    }

    public double getTimeRemaining() {
        return timeRemaining;
    }

    public boolean isMorning() {
        return isMorning;
    }
}

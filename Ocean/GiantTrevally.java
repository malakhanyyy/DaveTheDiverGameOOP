import java.util.Random;
public class GiantTrevally extends MarineWildLife{
    private final int daveDamage;
    private int x=0, y=0;
    public GiantTrevally(int x, int y, int daveDamage){
        this.daveDamage = daveDamage;
        this.x=x;
        this.y=y;
    }
    public void attack(Dave dave){
        dave.recievedDamage(daveDamage);
    }
    @Override
    public void swimmingPath() {
        x+=(int)(Math.random()5)-2;
        y+=(int)(Math.random()*3)-1;
    }

}
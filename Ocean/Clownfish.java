import java.util.Random;
public class ClownFish extends MarineWildLife{
    private int x=0, y=0;
    public ClownFish(int x, int y){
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
    public void flee(){
            x+=(Math.random() < 0.5 ? -1 : 1) * 10;   // dart away quickly
    }

}
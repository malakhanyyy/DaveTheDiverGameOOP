import java.util.Random;
public class GiantSquid extends MarineWildLife{
    private int x = 0, y = 0;

    GiantSquid(int x, int y){
        super(depthLevel,meatQuality,healthPoints,name,weight,fishDamage);
        this.x = x;
        this.y = y;
    }
    public void swimmingPath() {
        y+=(int)(Math.random()*3)-1;   // slow drifting in the deep
    }

}
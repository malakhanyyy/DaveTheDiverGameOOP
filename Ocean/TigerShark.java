import java.util.Random;
public class TigerShark extends MarineWildLife{
    private final int daveDamage;
    private int x=0, y=0;

    public TigerShark(int daveDamage, int x,int y){
        super(depthLevel,meatQuality,healthPoints,name,weight,fishDamage);
        this.daveDamage=daveDamage;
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
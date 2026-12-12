public class blueFinTuna() extends MarineWildLife{
    private int x=0, y=0;
    public blueFinTuna(int x, int y){
        super(depthLevel,meatQuality,healthPoints,name,weight,fishDamage);
        this.x=x;
        this.y=y;
    }
    public boolean VIPfavorite(){
        return true;
    }
    @Override
    public void swimmingPath() {
        System.out.println("GiantTrevally is swimming.");
        x+=(int)(Math.random()5)-2;
        y+=(int)(Math.random()*3)-1;
    }
}
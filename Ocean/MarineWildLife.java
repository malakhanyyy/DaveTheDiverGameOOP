//FlameTip,
//TranquilizerDart,
//Ocean, DepthZone,
//MarineWildlife

public abstract class MarineWildLife {
//    MarineWildLife
//~depthlevel:String
    String depthLevel;
//+meatquality:int
    public int meatQuality;
//+healthpoints:int
    public int healthPoints;

//-name:String
    private String name;
//+weight:int
    public int weight;
//#fishDamage:final int
    protected final int fishDamage;
//+MarineWildLife(String,int,int,String,int,int)
    public MarineWildLife(String depthLevel, int meatQuality, int healthPoints, String name, int weight,
                          int fishDamage){
        this.depthLevel=depthLevel;
        this.meatQuality=meatQuality;
        this.healthPoints=healthPoints;
        this.name=name;
        this.weight= weight;
        this.fishDamage=fishDamage;
    }

//+ abstract swimmingPath():void
    public abstract void swimmingPath();
        // random function

//+swim():void
    public void swim(){
        //GUI stuff here i think
        swimmingPath();
    }
//+recievedDamage(int):void
    public void recievedDamage(int fishDamage){
        healthPoints = healthPoints - fishDamage;
    }
//+getname(String): String
    public String getName(){
        return name;
    }

}

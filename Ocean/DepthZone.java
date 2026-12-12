public class DepthZone {
//    DepthZone
//    public int [] MarineWildLife = new MarineWildLife[];
//-maxDepth:int
    private int maxDepth;
//-minDepth:int
    private int minDepth;
//-zoneName:String
    private String zoneName;
//-pressure level: int
    private int pressureLevel;
//+DepthZone(int,int,int,String)
    public DepthZone(int maxDepth, int minDepth, int pressureLevel, String zoneName){
        this.maxDepth=maxDepth;
        this.minDepth=minDepth;
        this.pressureLevel = pressureLevel;
        this.zoneName=zoneName;
    }

//+contains(int):boolean
    public boolean contains(int depth){
        if (depth <= maxDepth && depth>= minDepth){
            return true;
        }
        else return false;
    }
}

public class FlameTip extends Weapons{
//    Weapons <abstract>
//            #damage:int
//+level:int
//+weapons(int,int)
//+abstract attack()
//+getDamage():int


//    FlameTip
//+FlameTip(int,int)
//+ attack(MarineWildLife):void
    public FlameTip(int damage, int level){
        super(damage, level);
    }
    public void attack(MarineWildLife fish){
        fish.recievedDamage(damage);
    }
}

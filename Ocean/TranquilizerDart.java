public class TranquilizerDart extends Weapons{

    //    Weapons <abstract>
//            #damage:int
//+level:int
//+weapons(int,int)
//+abstract attack()
//+getDamage():int


//    TranquilizerDart

//+TranquilizerDart(int,int)
    public TranquilizerDart(int damage, int level){
        super(damage, level);
    }
//+ attack (MarineWildLife): void
    public void attack(MarineWildLife fish){
        fish.recievedDamage(getDamage());
    }





}

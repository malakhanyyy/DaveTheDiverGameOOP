public class Ocean {
//    Ocean
//+zone:DepthZone[]
public DepthZone[] zone = new DepthZone[3];
//+ocean()
        public Ocean() {
            zone[0] = new DepthZone(99, 0, 0, "Shallow");
            zone[1] = new DepthZone(199, 100, 5, "Middle");
            zone[2] = new DepthZone(300, 200, 10, "Deep");
            //ay 7aga
        }

//+applypressure(dave:Dave,depth:int):void
    public void applyPressure(Dave dave, int depth){
        dave.recieveDamage();
    }
}

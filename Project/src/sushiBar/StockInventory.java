package sushiBar;

class StockInventory{
public int[] quantity;
//public CargoInverntory[] fishStock;
  public int meatQuality;

    public StockInventory(int meatQuality, int[] quantity /*CargoInventory[] fishStock*/) {
        this.meatQuality=meatQuality;
        this.quantity=quantity;
       // this.fishStock=fishStock;
    }

    public int[] getQuantity(String name) {
        for (int i = 0; i < 10 /*fishStock.length*/; i++) {
            if (quantity != null/*|| fishStock!= null*/ || name != null)
                return quantity;
        }
        return new int[0];
        //public void addfish(String[] fish, int[] quantity){}
    }
}
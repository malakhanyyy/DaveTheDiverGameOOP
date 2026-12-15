package sushiBar;
public static class Revenue {
    public double Balance;
    static public double totalEarning;

    public Revenue(double Balance, double totalEarning){
        this.Balance=Balance;
        this.totalEarning=totalEarning;
    }

    public  double calculateRevenue(double expences, double totalEarning){
        Balance=totalEarning-expences;
        return  Balance;
    }
    public  void updateBalance(double Balance){
        this.Balance+=Balance;
    }
}
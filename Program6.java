/**public class Program6 {
    public static void main(String[] args) {
        double cp=120;
        double sp=160;
        double profit= sp-cp;
        double ProfitPercent = (profit/cp) * 100;
        System.out.println("ProfitPercent: " + ProfitPercent );
    }
}  */


public class Program6 {
    public static void main(String[] args) {
        double CP = 120;
        double SP = 160;

        double profit = ((SP - CP) / CP) * 100;
        System.out.println(profit + "%");

    }
}

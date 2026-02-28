package Task5;

public class JavaApp {

    public void execute() {

        RevenueCalculator rc = new RevenueCalculator();

        String tier = "PRO";
        String[] addons = {"STORAGE", "AI-MODULE"};
        boolean yearly = true;
        int referrals = 4;

        rc.calculateRevenue(tier, addons, yearly, referrals);

        

    }

}

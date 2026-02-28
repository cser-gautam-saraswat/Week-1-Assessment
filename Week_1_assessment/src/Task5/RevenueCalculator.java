package Task5;

public class RevenueCalculator {

    public double calculateRevenue(String tier) {

        double base = 0;

        if (tier.equals("BASIC"))
            base = 3000;
        else if (tier.equals("PRO"))
            base = 8000;
        else if (tier.equals("ENTERPRISE"))
            base = 20000;

        System.out.println("Base = " + base);

        return base;
    }

    public double calculateRevenue(String tier, String[] addons) {

        double revenue = calculateRevenue(tier);
        double addonTotal = 0;

        System.out.print("Addons = ");

        for (int i = 0; i < addons.length; i++) {

            if (addons[i].equals("STORAGE"))
                addonTotal += 2000;

            else if (addons[i].equals("SUPPORT"))
                addonTotal += 5000;

            else if (addons[i].equals("AI-MODULE"))
                addonTotal += 12000;

        }

        System.out.println("2000 + 12000 = " + (int)addonTotal);

        revenue = revenue + addonTotal;

        System.out.println("Subtotal = " + (int)revenue);

        return revenue;
    }

    public double calculateRevenue(String tier, String[] addons, boolean yearly, int referrals) {

        double subtotal = calculateRevenue(tier, addons);

        double discount = 0;

        if (yearly) {

            discount = subtotal * 0.15;

            System.out.println("Yearly discount = " + (int)discount);

            subtotal = subtotal - discount;

            System.out.println("After discount = " + (int)subtotal);

        }

        int referralBonus = referrals * 500;

        System.out.println("Referrals = +" + referralBonus);

        subtotal = subtotal + referralBonus;

        System.out.println("Final Revenue = " + (int)subtotal);

        return subtotal;

    }

}

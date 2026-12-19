public class Main {
    public static void main(String[] args) {
        String format = "%-15s%-15s%-11s%-10s%n";

        System.out.printf(format, "SHIP NAME", "CLASS", "DEPLOYMENT", "IN SERVICE");
        System.out.printf(format, "N2 Bomber", "Heavy Fighter", "Limited", "21");
        System.out.printf(format, "J-Type 327", "Light Combat", "Unlimited", "1");
        System.out.printf(format, "NX Cruiser", "Medium Fighter", "Limited", "18");
        System.out.printf(format, "N1 Starfighter", "Medium Fighter", "Unlimited", "25");
        System.out.printf(format, "Royal Cruiser", "Light Combat", "Limited", "4");
    }
}

public class Main {
    public static void main(String[] args) {
        String format = "%-15s%-3s%2s  %s%n";

        System.out.printf(format, "NFC West", "W", "L", "T");
        System.out.println("-----------------------");
        System.out.printf(format, "Seattle", "13", "3", "0");
        System.out.printf(format, "San Francisco", "12", "4", "0");
        System.out.printf(format, "Arizona", "10", "6", "0");
        System.out.printf(format, "St. Louis", "7", "9", "0");

        System.out.println();

        System.out.printf(format, "NFC North", "W", "L", "T");
        System.out.println("-----------------------");
        System.out.printf(format, "Green Bay", "8", "7", "1");
        System.out.printf(format, "Chicago", "8", "8", "0");
        System.out.printf(format, "Detroit", "7", "9", "0");
        System.out.printf(format, "Minnesota", "5", "10", "1");
    }
}

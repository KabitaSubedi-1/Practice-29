public class SimpleInterestCalculator {
    public static void main(String[] args) {
        double principal = 1500.0;
        double rate = 5.5;
        int time = 3;

        printHeader();

        double interest = calculateSimpleInterest(principal, rate, time);
        double totalAmount = principal + interest;

        System.out.println("Principal: $" + principal);
        System.out.println("Rate: " + rate + "%");
        System.out.println("Time: " + time + " years");
        System.out.println("Simple Interest: $" + interest);
        System.out.println("Total Amount: $" + totalAmount);
    }

    public static void printHeader() {
        System.out.println("Simple Interest Calculator");
        System.out.println("----------------------------");
    }

    public static double calculateSimpleInterest(double principal, double rate, int time) {
        return (principal * rate * time) / 100;
    }
}

public class EmployeeSalaryCalculator {
    public static void main(String[] args) {
        String employeeName = "Kabita";
        int hoursWorked = 45;
        double hourlyRate = 18.50;

        printHeader(employeeName);

        double regularPay = calculateRegularPay(hoursWorked, hourlyRate);
        double overtimePay = calculateOvertimePay(hoursWorked, hourlyRate);
        double totalPay = regularPay + overtimePay;

        System.out.println("Hours Worked: " + hoursWorked);
        System.out.println("Hourly Rate: $" + hourlyRate);
        System.out.println("Regular Pay: $" + regularPay);
        System.out.println("Overtime Pay: $" + overtimePay);
        System.out.println("Total Salary: $" + totalPay);
    }

    public static void printHeader(String employeeName) {
        System.out.println("Employee Salary Calculator");
        System.out.println("Employee Name: " + employeeName);
        System.out.println("----------------------------");
    }

    public static double calculateRegularPay(int hoursWorked, double hourlyRate) {
        if (hoursWorked > 40) {
            return 40 * hourlyRate;
        }

        return hoursWorked * hourlyRate;
    }

    public static double calculateOvertimePay(int hoursWorked, double hourlyRate) {
        if (hoursWorked > 40) {
            int overtimeHours = hoursWorked - 40;
            return overtimeHours * hourlyRate * 1.5;
        }

        return 0;
    }
}

public class TemperatureConverter {
    public static void main(String[] args) {
        double celsius = 25.0;
        double fahrenheit = 77.0;

        printHeader();

        double convertedToFahrenheit = celsiusToFahrenheit(celsius);
        double convertedToCelsius = fahrenheitToCelsius(fahrenheit);

        System.out.println(celsius + " Celsius = " + convertedToFahrenheit + " Fahrenheit");
        System.out.println(fahrenheit + " Fahrenheit = " + convertedToCelsius + " Celsius");
    }

    public static void printHeader() {
        System.out.println("Temperature Converter");
        System.out.println("----------------------------");
    }

    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }
}

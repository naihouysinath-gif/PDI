package Lab3;

import java.util.Scanner;

public class Practice2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of cities: ");
        int n = scanner.nextInt();
        scanner.nextLine();

        if (n <= 0) {
            System.out.println("Invalid number");
            return;
        }

        CityTemperature[] cities = new CityTemperature[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nCity " + (i + 1));
            System.out.print("City Name: ");
            String name = scanner.nextLine();
            System.out.print("Temperature in Celsius: ");
            double tempC = scanner.nextDouble();
            scanner.nextLine();

            cities[i] = new CityTemperature(name, tempC);
        }

        System.out.println("\n--- Temperature Conversions ---");
        for (CityTemperature c : cities) {
            c.displayInfo();
        }
    }
}

class CityTemperature {
    String cityName;
    double celsius;

    public CityTemperature(String cityName, double celsius) {
        this.cityName = cityName;
        this.celsius = celsius;
    }

    public double toFahrenheit() {
        return (celsius * 9.0 / 5.0) + 32;
    }

    public void displayInfo() {
        double fahrenheit = toFahrenheit();
        System.out.println("City: " + cityName + " | Celsius: " + celsius + "°C | Fahrenheit: " + fahrenheit + "°F");
    }
}

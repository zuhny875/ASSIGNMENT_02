package task12;

public class Solution {
    public static String city = "Tokyo";
    public static double population = 34.5;

    public static void main() {
        printCityPopulation("Jakarta", 25.3);
        printCityPopulation("Seoul", 25.2);
        printCityPopulation("Delhi", 23.1);
        printCityPopulation("New York City", 21.6);
    }

    public static void printCityPopulation(String cityName, double cityPopulation) {
        System.out.println("The population of the city " + cityName + " is " + cityPopulation + " million.");
        System.out.println("While the most populous city " + city + " has a population of " + population + " million.");
    }
}

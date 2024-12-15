import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {
        fileLoader("map1.txt");
    }

    private static void fileLoader(String fileName) {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line = reader.readLine();
            if (line != null) {
                int cityCount = Integer.parseInt(line.trim());
                System.out.println("City Count: " + cityCount);

                String[] cityNames = reader.readLine().split(" ");
                CountryMap countryMap = new CountryMap(cityCount);


                for (int i = 0; i < cityCount; i++) {
                    City city = new City(cityNames[i]);
                    countryMap.addCity(i, city);
                }

                line = reader.readLine();
                int routeCount = Integer.parseInt(line.trim());
                System.out.println("Route Count: " + routeCount);


            }



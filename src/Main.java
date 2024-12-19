import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {

        if (args.length < 1) {
            System.out.println("Error: Please provide the input file name as a command-line argument.");
            return;
        }


        String inputFileName = args[0];

        try {
            FileReader fileReader = new FileReader(inputFileName);
            int character;
            StringBuilder currentLine = new StringBuilder();


            int numCities = -1;
            while ((character = fileReader.read()) != -1) {
                if (character == '\n') {
                    break;
                }
                currentLine.append((char) character);
            }

            try {
                numCities = Integer.parseInt(currentLine.toString().trim());
            } catch (NumberFormatException e) {
                System.out.println("Error Line: 1 Invalid number of cities");
                return;
            }

            currentLine.setLength(0);
            String[] cityNames = null;
            while ((character = fileReader.read()) != -1) {
                if (character == '\n') {
                    break;
                }
                currentLine.append((char) character);
            }

            cityNames = currentLine.toString().split(" ");
            if (cityNames.length != numCities) {
                System.out.println("Error Line: 2 The number of city labels doesn't match the number of cities");
                return;
            }

            CountryMap map = new CountryMap(numCities, numCities * (numCities - 1) / 2);

            for (String name : cityNames) {
                map.addCity(new City(name));
            }

            currentLine.setLength(0);
            int numRoutes = -1;
            while ((character = fileReader.read()) != -1) {
                if (character == '\n') {
                    break;
                }
                currentLine.append((char) character);
            }

            try {
                numRoutes = Integer.parseInt(currentLine.toString().trim());
            } catch (NumberFormatException e) {
                System.out.println("Error Line: " + (numCities + 3) + " Invalid number of routes");
                return;
            }

            for (int i = 0; i < numRoutes; i++) {
                currentLine.setLength(0);
                String[] routeInfo = null;
                while ((character = fileReader.read()) != -1) {
                    if (character == '\n') {
                        break;
                    }
                    currentLine.append((char) character);
                }

                routeInfo = currentLine.toString().split(" ");
                if (routeInfo.length != 3) {
                    System.out.println("Error Line: " + (numCities + 4 + i) + " Invalid route format");
                    return;
                }
                City city1 = map.getCityByName(routeInfo[0]);
                City city2 = map.getCityByName(routeInfo[1]);
                int time;
                try {
                    time = Integer.parseInt(routeInfo[2]);
                } catch (NumberFormatException e) {
                    System.out.println("Error Line: " + (numCities + 4 + i) + " Invalid route time");
                    return;
                }

                if (city1 == null || city2 == null) {
                    System.out.println("Error Line: " + (numCities + 4 + i) + " Invalid cities in route");
                    return;
                }

                map.addRoute(new Route(city1, city2, time));
            }

            currentLine.setLength(0);
            String[] query = null;
            while ((character = fileReader.read()) != -1) {
                if (character == '\n') {
                    break;
                }
                currentLine.append((char) character);
            }

            query = currentLine.toString().split(" ");
            if (query.length != 2) {
                System.out.println("Error Line: " + (numCities + numRoutes + 4) + " Invalid start or end city");
                return;
            }

            City startCity = map.getCityByName(query[0]);
            City endCity = map.getCityByName(query[1]);

            if (startCity == null || endCity == null) {
                System.out.println("Error Line: " + (numCities + numRoutes + 4) + " Invalid starting or ending city");
                return;
            }

            fileReader.close();

            WayFinder finder = new WayFinder(map);

            System.out.println("File read is successful");

            City[] fastestRoute = finder.findFastestRoute(startCity, endCity);

            FileWriter writer = new FileWriter("output.txt");

            if (fastestRoute != null) {
                StringBuilder result = new StringBuilder("Fastest Way: ");
                for (City city : fastestRoute) {
                    result.append(city.name).append(" -> ");
                }
                result.setLength(result.length() - 4);
                result.append("\nTotal Time: ").append(finder.calculatePathTime(fastestRoute, map)).append(" min");

                writer.write(result.toString());
                writer.close();
            } else {
                writer.write("No route exists between the specified cities.");
                writer.close();
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found");
        } catch (IOException e) {
            System.out.println("Error reading or writing files.");
        }
    }
}

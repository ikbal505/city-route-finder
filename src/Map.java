public class Map {
    private City[] cities;
    private int[][] routes;

    public Map(int numberOfCities) {
        cities = new City[numberOfCities];
        routes = new int[numberOfCities][numberOfCities];

        for (int i = 0; i < numberOfCities; i++) {
            for (int j = 0; j < numberOfCities; j++) {
                routes[i][j] = -1;
            }
        }
    }
    }



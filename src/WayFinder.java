class WayFinder {
    private CountryMap map;
    private int bestTime = Integer.MAX_VALUE;
    private City[] bestPath;

    public WayFinder(CountryMap map) {
        this.map = map;
    }

    public City[] findFastestRoute(City start, City end) {

        City[] currentPath = new City[map.cityCount];
        boolean[] visited = new boolean[map.cityCount];

        bruteForce(start, end, currentPath, visited, 0, 0);

        return bestPath;
    }

    private void bruteForce(City current, City end, City[] currentPath, boolean[] visited, int currentTime, int pathIndex) {
        int currentIndex = getIndex(current);
        if (visited[currentIndex]) {
            return;
        }


        visited[currentIndex] = true;
        currentPath[pathIndex] = current;


        if (current.equals(end)) {
            if (currentTime < bestTime) {
                bestTime = currentTime;
                bestPath = new City[pathIndex + 1];
                System.arraycopy(currentPath, 0, bestPath, 0, pathIndex + 1);
            }
        } else {

            Route[] routesFromCity = map.getRoutesFromCity(current);
            for (Route route : routesFromCity) {

                if (route == null) {
                    continue;
                }

                bruteForce(route.city2, end, currentPath, visited, currentTime + route.time, pathIndex + 1);
            }
        }
        visited[currentIndex] = false;
    }

    private int getIndex(City city) {
        for (int i = 0; i < map.cityCount; i++) {
            if (map.cities[i].name.equals(city.name)) {
                return i;
            }
        }
        return -1;
    }

    public int calculatePathTime(City[] path, CountryMap map) {
        int totalTime = 0;
        for (int i = 0; i < path.length - 1; i++) {
            City city1 = path[i];
            City city2 = path[i + 1];
            for (Route route : map.routes) {
                if ((route.city1.equals(city1) && route.city2.equals(city2)) ||
                        (route.city1.equals(city2) && route.city2.equals(city1))) {
                    totalTime += route.time;
                    break;
                }
            }
        }
        return totalTime;
    }
}
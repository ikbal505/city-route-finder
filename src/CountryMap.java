class CountryMap {
    City[] cities;
    Route[] routes;
    int cityCount;
    int routeCount;

    public CountryMap(int maxCities, int maxRoutes) {
        this.cities = new City[maxCities];
        this.routes = new Route[maxRoutes];
        this.cityCount = 0;
        this.routeCount = 0;
    }

    public void addCity(City city) {
        cities[cityCount++] = city;
    }

    public void addRoute(Route route) {
        routes[routeCount++] = route;
    }

    public City getCityByName(String name) {
        for (int i = 0; i < cityCount; i++) {
            if (cities[i].name.equals(name)) {
                return cities[i];
            }
        }
        return null;
    }

    public Route[] getRoutesFromCity(City city) {
        Route[] cityRoutes = new Route[routeCount];
        int index = 0;
        for (int i = 0; i < routeCount; i++) {
            if (routes[i].city1.equals(city)) {
                cityRoutes[index++] = routes[i];
            }
        }
        return cityRoutes;
    }
}




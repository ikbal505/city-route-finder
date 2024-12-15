public class WayFinder {

    private CountryMap countryMap;

    public WayFinder(CountryMap countryMap) {
        this.countryMap = countryMap;
    }

    public void findPath(String city1, String city2) {
        System.out.println("Searching Routes For City: " + city1);
        boolean found = recFunc(countryMap.getCity(city1), city2);
        if (found) {
            System.out.println("Problem has a solution!");
        } else {
            System.out.println("Problem has no solution!");
        }
    }

    private boolean recFunc(City source, String dest) {
        for (int i = 0; i < source.getRouteCities().length; i++) {
            if (source.getRouteCities()[i] == null)
                continue;
            String cityCode = source.getRouteCities()[i];
            if (cityCode.equals(dest)) {
                System.out.println("SOURCE: " + source.getName() + " CITY: " + cityCode + " DISTANCE: " + source.getRouteTimes()[i]);
                return true;
            }
            if (recFunc(countryMap.getCity(cityCode), dest)) {
                System.out.println("SOURCE: " + source.getName() + " CITY: " + cityCode + " DISTANCE: " + source.getRouteTimes()[i]);
                return true;
            }
        }
        return false;
    }
}



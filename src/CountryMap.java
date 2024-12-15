public class CountryMap {

    private City[] cityList;
    private int cityCount;

    public CountryMap(int cityCount) {
        this.cityCount = cityCount;
        this.cityList = new City[cityCount];
    }

    public void addCity(int index, City city) {
        cityList[index] = city;
    }

    public City getCity(String name) {
        for (City city : cityList) {
            if (city != null && city.getName().equals(name)) {
                return city;
            }
        }
        return null;
    }

    public int getCityCount() {
        return cityCount;
    }

    public City[] getCityList() {
        return cityList;
    }
}




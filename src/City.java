public class City {

    private String name;
    private String[] routeCities;
    private int[] routeTimes;

    public City(String name) {
        this.name = name;
        this.routeCities = new String[20];
        this.routeTimes = new int[20];
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String[] getRouteCities() {
        return routeCities;
    }

    public void setRouteCities(String[] routeCities) {
        this.routeCities = routeCities;
    }

    public int[] getRouteTimes() {
        return routeTimes;
    }

    public void setRouteTimes(int[] routeTimes) {
        this.routeTimes = routeTimes;
    }
}

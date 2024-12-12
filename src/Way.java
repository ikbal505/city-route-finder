
public class Way {

        private City fromCity;
        private City toCity;
        private int time;

        public Way(City fromCity, City toCity, int time) {
            this.fromCity = fromCity;
            this.toCity = toCity;
            this.time = time;
        }

        public City getFromCity() {
            return fromCity;
        }

        public City getToCity() {
            return toCity;
        }

        public int getTime() {
            return time;
        }

    public void setFromCity(City fromCity) {
        this.fromCity = fromCity;
    }

    public void setTime(int time) {
        this.time = time;
    }

    public void setToCity(City toCity){
    }
}



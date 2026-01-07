package Task12;

public class Task12 {

    public static void main(String[] args) {
        System.out.println(new Today(WeatherType.CLOUDY));
    }

    static class Today implements Weather {
        private String type;

        Today(String type) {
            this.type = type;
        }

        @Override
        public String getWeatherType() {
            return type;
        }

        @Override
        public String toString() {
            return "Today it will be " + getWeatherType();
        }
    }
}

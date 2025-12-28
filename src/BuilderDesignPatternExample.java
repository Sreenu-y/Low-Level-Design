class Car {
    private String engine;
    private String color;
    private int wheels;
    private int seats;
    private boolean sunroof;
    private boolean navigationSystem;

    private Car(CarBuilder builder) {
        this.engine = builder.engine;
        this.color = builder.color;
        this.wheels = builder.wheels;
        this.seats = builder.seats;
        this.sunroof = builder.sunroof;
        this.navigationSystem = builder.navigationSystem;;
    }

    public String getEngine() {
        return engine;
    }

    public String getColor() {
        return color;
    }

    public int getSeats() {
        return seats;
    }

    public int getWheels() {
        return wheels;
    }

    public boolean isSunroof() {
        return sunroof;
    }

    public boolean isNavigationSystem() {
        return navigationSystem;
    }

    public static class CarBuilder {
        private String engine;
        private int wheels = 4;
        private int seats = 5;
        private String color = "Black";
        private boolean sunroof = false;
        private boolean navigationSystem = false;

        public CarBuilder setEngine(String engine) {
            this.engine = engine;
            return this;
        }

        public CarBuilder setWheels(int wheels) {
            this.wheels = wheels;
            return this;
        }

        public CarBuilder setSeats(int seats) {
            this.seats = seats;
            return this;
        }

        public CarBuilder setColor(String color) {
            this.color = color;
            return this;
        }

        public CarBuilder setSunroof(boolean sunroof) {
            this.sunroof = sunroof;
            return this;
        }

        public CarBuilder setNavigationSystem(boolean navigationSystem) {
            this.navigationSystem = navigationSystem;
            return this;
        }

        public Car build() {
            return new Car(this);
        }
        
    }
}

public class BuilderDesignPatternExample {
    public static void main(String[] args) {
        Car.CarBuilder builder = new Car.CarBuilder();
        Car car = builder.setEngine("V8")
                .setColor("White")
                .setWheels(4)
                .setSeats(6)
                .setSunroof(true)
                .build();

        System.out.println(car.getColor() + car.getEngine() + car.getSeats());
    }
}

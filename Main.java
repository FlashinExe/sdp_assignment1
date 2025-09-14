import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Car car = new Car.Builder()
                .withMake("Toyota")
                .withModel("Camry")
                .withYear(2025)
                .withColor("Pearl White")
                .withEngine("V6")
                .build();

        System.out.println("Built car: " + car.getMake());

        try {
            Car invalid = new Car.Builder()
                    .withMake(" ")
                    .withModel("Civic")
                    .withYear(1800)
                    .build();
            System.out.println(invalid);
        } catch (IllegalStateException ex) {
            System.out.println("Validation failed when building car: " + ex.getMessage());
        }
    }
}

class Car {
    private final String make;
    private final String model;
    private final int year;
    private final String color;
    private final String engine;

    private Car(Builder builder) {
        this.make = builder.make;
        this.model = builder.model;
        this.year = builder.year;
        this.color = builder.color;
        this.engine = builder.engine;
    }

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public String getColor() {
        return color;
    }

    public String getEngine() {
        return engine;
    }

    public static class Builder {
        private String make;
        private String model;
        private int year;
        private String color;
        private String engine;

        public Builder withMake(String make) {
            this.make = make;
            return this;
        }

        public Builder withModel(String model) {
            this.model = model;
            return this;
        }

        public Builder withYear(int year) {
            this.year = year;
            return this;
        }

        public Builder withColor(String color) {
            this.color = color;
            return this;
        }

        public Builder withEngine(String engine) {
            this.engine = engine;
            return this;
        }

        public Car build() {
            validate();
            return new Car(this);
        }

        private void validate() {
            if (make == null || make.trim().isEmpty()) {
                throw new IllegalStateException("Make cannot be blank");
            }
            if (model == null || model.trim().isEmpty()) {
                throw new IllegalStateException("Model cannot be blank");
            }
            if (year < 1886 || year > 2100) { // first car invented ~1886
                throw new IllegalStateException("Year must be between 1886 and 2100");
            }
        }
    }
}
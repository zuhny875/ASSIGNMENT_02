package OOPpt2_10;

public class Solution {
    static class Car {
        private String model;
        private int year;

        public Car(String model, int year) {
            this.model = model;
            this.year = year;
        }

        @Override
        public int hashCode() {
            return model.hashCode() + year;
        }
    }
}

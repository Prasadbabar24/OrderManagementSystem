package CollectionFrameworkAssignment;

import java.util.*;

class Car1 implements Comparable<Car1> {
    public String brand;
    public String model;
    public int year;

    public Car1(String b, String m, int y) {
        brand = b;
        model = m;
        year = y;
    }

    // Override toString() for easy printing
    @Override
    public String toString() {
        return "Car{brand='" + brand + "', model='" + model + "', year=" + year + "}";
    }

    // Implement compareTo for sorting by model
    @Override
    public int compareTo(Car1 other) {
        return this.model.compareTo(other.model);
    }
}

public class Q6_CarSorter {
    public static void main(String[] args) {
        List<Car1> cars = new ArrayList<>();
        cars.add(new Car1("Honda", "Accord", 2020));
        cars.add(new Car1("Toyota", "Camry", 2018));
        cars.add(new Car1("Ford", "Focus", 2019));

        Collections.sort(cars);

        for (Car1 car : cars) {
            System.out.println(car);
        }
    }
}


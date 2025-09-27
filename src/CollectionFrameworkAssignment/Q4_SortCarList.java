package CollectionFrameworkAssignment;

import java.util.*;

class Car {
    public String brand;
    public String model;
    public int year;

    public Car(String b, String m, int y) {
        brand = b;
        model = m;
        year = y;
    }

    @Override
    public String toString() {
        return "Car{brand='" + brand + "', model='" + model + "', year=" + year + "}";
    }
}

public class Q4_SortCarList {
    public static void main(String[] args) {
        List<Car> cars = new ArrayList<>();
        cars.add(new Car("Toyota", "Camry", 2018));
        cars.add(new Car("Honda", "Accord", 2020));
        cars.add(new Car("Ford", "Mustang", 2019));

//        Collections.sort(cars, new Comparator<Car>() {
//
//            @Override
//            public int compare(Car c1, Car c2) {
//                int modelcom=c1.model.compareTo(c2.model);
//                if (modelcom==0){
//                    return Integer.compare(c1.year, c2.year);
//                }
//                return modelcom;
//            }
//        });
//
//        for (Car car : cars) {
//            System.out.println(car);
//        }


        // Sort by model, then by year
        cars.sort(new Comparator<Car>() {
            @Override
            public int compare(Car c1, Car c2) {
                int modelCompare = c1.model.compareTo(c2.model);
                if (modelCompare == 0) {
                    return Integer.compare(c1.year, c2.year);
                }
                return modelCompare;
            }
        });

        // Print sorted list
        for (Car car : cars) {
            System.out.println(car);
        }
    }
}


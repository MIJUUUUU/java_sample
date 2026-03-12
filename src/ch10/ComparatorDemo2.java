package ch10;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class ComparatorDemo2 {
    public static void main(String[] args) {
    List<Car> list=   Car.cars.subList(3,7); // 3,4,5,6 번째 자동차를 리스트로 만들어보자.
    System.out.println(list.size());

    Car[] cars = list.toArray(new Car[4]);

    System.out.println(Arrays.toString(cars));

    Comparator<Car> modelComparator =
        Comparator.comparing(Car::getModel);

    Arrays.sort(cars, modelComparator);
    System.out.println(Arrays.toString(cars));

    Comparator<Car> ageComparator = Comparator.comparing(Car::getAge);

     Arrays.sort(cars, ageComparator);
    System.out.println(Arrays.toString(cars));

     Comparator<Car> getMileageComparator = Comparator.comparing(Car::getMileage);

     Arrays.sort(cars, getMileageComparator);
      System.out.println(Arrays.toString(cars));

     Arrays.sort(cars, getMileageComparator.reversed());
      System.out.println(Arrays.toString(cars));

      String[] strs = {"c", "a", "b"};
      Arrays.sort(strs, Comparator.reverseOrder());
      System.out.println(Arrays.toString(strs));



}
}


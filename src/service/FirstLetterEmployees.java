package service;

import entities.Employee;

import java.util.List;
import java.util.stream.Collectors;

public class FirstLetterEmployees {

    public static void firstLetter(List<Employee> list, String firstLetter){

        List<Double> mEmployees = list.stream()
                .filter(x -> x.getName()
                        .startsWith(firstLetter))
                .map(x -> x.getSalary())
                .collect(Collectors.toList());

        System.out.println("Sum of salary of people whose name starts with '" + firstLetter + "': " + String.format("%.2f", mEmployees.stream().reduce(0.0, (x, y) -> x + y)));
    }
}

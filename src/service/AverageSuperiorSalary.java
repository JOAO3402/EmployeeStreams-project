package service;

import entities.Employee;
import java.util.List;
import java.util.stream.Collectors;

public class AverageSuperiorSalary {

    public static void superiorAvg(List<Employee> list, Double amount){

        List<String> sList = list.stream()
                .filter(x -> x.getSalary() > amount)
                .map(x -> x.getEmail())
                .collect(Collectors.toList());

        System.out.println("Email of people whose salary is more than " + amount + ":");

        sList.stream().sorted().forEach(System.out::println);
    }
}

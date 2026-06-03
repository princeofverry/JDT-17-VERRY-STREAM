package com.indivaragroup.employee.service;

import com.indivaragroup.employee.model.Employee;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EmployeeService {
    public void sortByName(List<Employee> employees) {
        employees.stream()
                .sorted(Comparator.comparing(Employee::getName))
                .forEach(System.out::println); // terminal
    }

    public void sortBySalary(List<Employee> employees) {
        employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .forEach(System.out::println);
    }

    public void sortByCity(List<Employee> employees) {
        employees.stream()
                .sorted(Comparator.comparing(Employee::getAddress))
                .forEach(System.out::println);

        employees.stream()
                .collect(Collectors.groupingBy(Employee::getAddress, Collectors.counting()))
                .forEach((city, count) -> System.out.println(city + " : " + count));
    }

    public void countCity(List<Employee> employees) {
        Map<String, Long> cityCount = employees.stream()
                .collect(Collectors.groupingBy(Employee::getAddress, Collectors.counting()));

        cityCount.forEach((city, count) -> System.out.println(city + " : " + count));
    }

    public void countGenderV2(List<Employee> employees) {
        employees.stream()
                .collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()))
                .forEach((gender, count) -> System.out.println((gender.equals('L') ? "LAKI-LAKI" : "PEREMPUAN") + " = " + count));
    }

    public void countGender(List<Employee> employees) {
        Map<Character, Long> genderCount = employees.stream()
                .collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));

        genderCount.forEach((gender, count) -> {
            String label = gender.equals('L') ? "PRIA" : "WANITA";

            System.out.println(label + " : " + count);
        });
    }
}

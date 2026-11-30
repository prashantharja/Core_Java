package com.JavaReleases.Java8.Streams;

import  com.JavaReleases.Java8.Streams.EmployeeRecord;
import java.util.*;
import java.util.stream.Collectors;

public class Employee {





    public static void main(String[] args) {


        List<EmployeeRecord> empList = List.of(
                new EmployeeRecord(1, "John Doe", 30, 50000, "Male", "IT", "New York", 2015),
                new EmployeeRecord(2, "Jane Smith", 28, 60000, "Female", "HR", "Los Angeles", 2016),
                new EmployeeRecord(3, "Mike Johnson", 35, 70000, "Male", "Finance", "Chicago", 2014),
                new EmployeeRecord(4, "Emily Davis", 32, 55000, "Female", "IT", "New York", 2017),
                new EmployeeRecord(5, "David Wilson", 29, 65000, "Male", "HR", "Los Angeles", 2018),
                new EmployeeRecord(6, "Ruth", 36, 85000, "Female", "Finance", "Jerusalem", 2013),
                new EmployeeRecord(7, "Sarah", 35, 75000, "Female", "IT", "New York", 2019)
        );

        //grouping by city or age
        Map<String, List<EmployeeRecord>> empByCity = empList.stream()
                .collect(Collectors.groupingBy(EmployeeRecord::city));

        System.out.println("Employees grouped by city: " + empByCity);

       /* for (Map.Entry<String, List<EmployeeRecord>> stringListEntry : empByCity.entrySet()) {

            System.out.println("City: " + stringListEntry.getKey());

            for (EmployeeRecord employeeRecord : stringListEntry.getValue()) {
                System.out.println("Employee: " + employeeRecord.name() + ", Age: " + employeeRecord.age() + ", Salary: " + employeeRecord.salary());
            }
        }*/


        Map<Integer, List<EmployeeRecord>> empByAge = empList.stream()
                .collect(Collectors.groupingBy(EmployeeRecord::age));

        System.out.println("Employees grouped by age: " + empByAge);

        //count of Male and female employees
        Map<String, Long> empCountByGender = empList.stream().collect(Collectors.groupingBy(EmployeeRecord::gender, Collectors.counting()));
        System.out.println("Employee count by gender: " + empCountByGender);

        //count of Male and female employees in each department
        Map<String, Map<String, Long>> empCountByDeptAndGender = empList.stream().
                collect(Collectors.groupingBy(EmployeeRecord::deptName, Collectors.groupingBy(EmployeeRecord::gender, Collectors.counting())));

        System.out.println("Employee count by department and gender: " + empCountByDeptAndGender);

        //Print employee details whose age is greater than 28 in the organisation.
        Map<String, Integer> empDetailsByAge = empList.stream().filter(n -> n.age() > 28).collect(Collectors.toMap(EmployeeRecord::name, EmployeeRecord::age));
        System.out.println("Employee details whose age is greater than 28: " + empDetailsByAge);

        //Find maximum age/oldest of employee in the organisation.
        Optional<EmployeeRecord> oldestEmployee = empList.stream().sorted(Comparator.comparingInt(EmployeeRecord::age).reversed()).findFirst();
        oldestEmployee.ifPresent(employee -> System.out.println("Oldest employee: " + employee.name() + ", Age: " + employee.age()));

        //Print Average age of Male and Female Employees in the organisation.
        Map<String, Double> avgAgeByGender = empList.stream().collect(Collectors.groupingBy(EmployeeRecord::gender, Collectors.averagingDouble(EmployeeRecord::age)));
        System.out.println("Average age of employees by gender: " + avgAgeByGender);

        //Print Average age of Male and Female Employees in each department.
        Map<String, Map<String, Double>> avgAgebyDeptAndGender = empList.stream().collect(Collectors.groupingBy(EmployeeRecord::deptName,
                Collectors.groupingBy(EmployeeRecord::gender, Collectors.averagingDouble(EmployeeRecord::age))));

        System.out.println("Average age of employees by department and gender: " + avgAgebyDeptAndGender);

        //Print the number of employees in each department.
        Map<String, Long> empCountByDept = empList.stream().collect(Collectors.groupingBy(EmployeeRecord::deptName, Collectors.counting()));
        System.out.println("Employee count by department: " + empCountByDept);


        //Find the longest-serving employees in the organization
        Optional<EmployeeRecord> longestServingEmployee = empList.stream().min(Comparator.comparingInt(EmployeeRecord::yearOfJoining));


        System.out.println("Longest-serving employee: " + longestServingEmployee);

        //2th Highest salary.
        EmployeeRecord nthHighestSalaryEmployee = empList.stream()
                .sorted(Comparator.comparingDouble(EmployeeRecord::salary).reversed())
                .skip(1)
                .findFirst()
                .orElse(null);

        if (nthHighestSalaryEmployee != null) {
            System.out.println("2nd highest salary employee: " + nthHighestSalaryEmployee.name() + ", Salary: " + nthHighestSalaryEmployee.salary());
        } else {
            System.out.println("No employee found for the 2nd highest salary.");
        }

        //Sort employees by age and then by salary in descending order.
        List<EmployeeRecord> sortedEmployees = empList.stream()
                .sorted(Comparator.comparingInt(EmployeeRecord::age).thenComparing(Comparator.comparingDouble(EmployeeRecord::salary)))
                .toList();

        System.out.println("Employees sorted by age and then by salary in descending order: " + sortedEmployees);



    }
}
package com.JavaReleases.Java8.Lambdas;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.Predicate;

public class FunctionImpl {

    public static void main(String[] args){


        Function<Integer , Integer> square = (x) -> x * x;

        System.out.println("Square of 5: " + square.apply(5));


        Predicate<String> isNotEmpty = (s) -> !s.isEmpty();

        System.out.println("Is 'Hello' not empty? " + isNotEmpty.test("Hello"));
        System.out.println("Is '' not empty? " + isNotEmpty.test(""));

        BiPredicate<Integer, Integer> isGreaterThan = (a, b) -> a > b;

        System.out.println("Is 10 greater than 5? " + isGreaterThan.test(10, 5));
        System.out.println("Is 3 greater than 7? " + isGreaterThan.test(3, 7));

        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        filterNumbers(numbers, (n) -> n % 2 == 0).forEach(System.out::println);
        filterNumbers(numbers, n -> n> 5).forEach(n ->System.out.println(n));
    }

    static List<Integer> filterNumbers(List<Integer> numbers, Predicate<Integer> rule) {

        List<Integer> result = new ArrayList<>();

        for (Integer number : numbers) {
            if (rule.test(number)) {
                result.add(number);
            }
        }
        return result;
    }



}

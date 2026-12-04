package com.JavaReleases.Java8.Lambdas;

import java.util.function.Function;
import java.util.function.Predicate;

public class FunctionImpl {

    public static void main(String[] args){


        Function<Integer , Integer> square = (x) -> x * x;

        System.out.println("Square of 5: " + square.apply(5));


        Predicate<String> isNotEmpty = (s) -> !s.isEmpty();

        System.out.println("Is 'Hello' not empty? " + isNotEmpty.test("Hello"));
        System.out.println("Is '' not empty? " + isNotEmpty.test(""));




    }

}

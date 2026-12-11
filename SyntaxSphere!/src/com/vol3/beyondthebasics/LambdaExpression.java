package com.vol3.beyondthebasics;
import java.util.function.Predicate;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.function.Function;

// Functional Interface
// Definition: An interface containing exactly one abstract method.

@FunctionalInterface
interface Greeting {

    void welcome();

}

public class LambdaExpression{

    public static void main(String[] args) {

        // 1. Lambda Expression
        // Definition: A shorter way to implement a functional interface.

        Greeting g = () ->
                System.out.println("Welcome to Student Management");

        g.welcome();


        // 2. Supplier
        // Definition: Supplies a value without accepting any input.

        Supplier<Integer> marks = () -> 80;

        int mark = marks.get();


        // 3. Predicate
        // Definition: Accepts a value and returns true or false.

        Predicate<Integer> result = n -> n >= 50;

        System.out.println("Pass Status: " + result.test(mark));


        // 4. Function
        // Definition: Accepts an input and returns a result.

        Function<Integer, Integer> bonus = n -> n + 10;

        int finalMark = bonus.apply(mark);


        // 5. Consumer
        // Definition: Accepts a value and performs an operation
        // without returning a result.

        Consumer<Integer> display = n ->
                System.out.println("Final Mark: " + n);

        display.accept(finalMark);

    }
}

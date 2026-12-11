package com.vol3.beyondthebasics;
import java.util.Optional;

public class OptionalDemo {

    public static void main(String[] args) {

        // 1. Optional.of()
        // Creates an Optional object with a non-null value.
        Optional<String> name1 = Optional.of("Renuka");

        System.out.println("Name 1: " + name1.get());


        // 2. Optional.ofNullable()
        // Accepts both normal values and null.
        Optional<String> name2 = Optional.ofNullable(null);

        System.out.println("Name 2 present: " + name2.isPresent());


        // 3. Optional.empty()
        // Creates an empty Optional object.
        Optional<String> name3 = Optional.empty();

        System.out.println("Name 3 empty: " + name3.isEmpty());


        // 4. isPresent()
        // Returns true if a value is available.
        if (name1.isPresent()) {
            System.out.println("Name is available");
        }


        // 5. orElse()
        // Returns the actual value if available.
        // Otherwise, returns the default value.
        String result = name2.orElse("Unknown");

        System.out.println("Result: " + result);


        // 6. ifPresent()
        // Executes the given action only if a value is available.
        name1.ifPresent(n -> System.out.println("Welcome " + n));


        // 7. map()
        // Transforms the value inside Optional.
        Optional<String> upperName = name1.map(n -> n.toUpperCase());

        System.out.println("Uppercase: " + upperName.get());

    }
}

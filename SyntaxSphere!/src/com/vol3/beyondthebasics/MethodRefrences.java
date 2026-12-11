package com.vol3.beyondthebasics;
import java.util.function.Supplier;

public class MethodRefrences {

    // Static method
    static void display(String name) {
        System.out.println("Static Method: " + name);
    }

    // Instance method
    void show(String name) {
        System.out.println("Instance Method: " + name);
    }

    public static void main(String[] args) {

        // 1. Static Method Reference
        java.util.function.Consumer<String> c1 = MethodRefrences::display;
        c1.accept("Renuka");

        // 2. Instance Method Reference
        MethodRefrences obj = new MethodRefrences();
        java.util.function.Consumer<String> c2 = obj::show;
        c2.accept("Java Developer");

        // 3. Arbitrary Object Method Reference
        java.util.function.Consumer<String> c3 = System.out::println;
        c3.accept("Learning Java");

        // 4. Constructor Reference
        Supplier<MethodRefrences> c4 =MethodRefrences ::new;
        MethodRefrences obj2 = c4.get();

        System.out.println("Constructor Reference: Object Created");
    }
}

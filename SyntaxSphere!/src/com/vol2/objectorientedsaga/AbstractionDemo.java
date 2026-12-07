package com.vol2.objectorientedsaga;
abstract class Shapee{
	//abstract method
	abstract void area(); 
	
	//normal method
	void display() {
		System.out.print("Calculating area");
	}}
class Circlee extends Shapee{

    double radius = 5;

    // Implementing abstract method
    @Override
    void area() {
        double result = 3.14 * radius * radius;
        System.out.println("Area of Circle: " + result);
    }
}

// Main class
public class AbstractionDemo {

    public static void main(String[] args) {

        Circlee c = new Circlee();

        c.area();
        c.display();
    }
}
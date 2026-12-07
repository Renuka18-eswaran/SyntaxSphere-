package com.vol2.objectorientedsaga.Practice;
class Animal {
    void eat() {
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog is barking");
    }
}

		public class Practice7 {
		    public static void main(String[] args) {

		        // Upcasting
		        Animal a = new Dog();

		        a.eat();

		        // This is not allowed:
		        // Dog d = new Animal();
		    }
		}

	



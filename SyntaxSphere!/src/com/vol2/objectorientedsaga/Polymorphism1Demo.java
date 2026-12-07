package com.vol2.objectorientedsaga;
class Calculator{
	int add(int a,int b) {
		return a+b;
	}
	double add(double a,double b) {
		return a+b;
	}
	int add(int a,int b,int c) {
		return a+b+c;
	}
}
public class Polymorphism1Demo {

	public static void main(String[] args) {
		Calculator c=new Calculator();
		System.out.println(c.add(5.5, 5.5));
		System.out.println(c.add(5,5,5));
		System.out.println(c.add(10,5));



	}

}

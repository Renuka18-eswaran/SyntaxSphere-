package com.vol2.objectorientedsaga;
class Bike{
	String brand;
	String color;
	int speed;

void accelerate(int speed) {
	System.out.println(brand+speed);
}
void brake() {
	speed=0;
	System.out.println(brand+"stopped");
}
void showDetails() {
	System.out.println("car["+brand+color+speed+"]");
}
public class ClassobjectDemo {

	public static void main(String[] args) {
		Bike b1=new Bike();
		b1.brand="Pulsar";
		b1.color="black";
		
		Bike b2=new Bike();
		b2.brand="KTM";
		b2.color="orange";
		
		b1.accelerate(40);
		b2.accelerate(50);

		b1.showDetails();
		b2.showDetails();
		
		b1.brake();
	}

	
}}

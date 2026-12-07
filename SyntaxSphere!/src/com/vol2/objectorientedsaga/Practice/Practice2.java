package com.vol2.objectorientedsaga.Practice;
//Build	Vehicle	->	Car	->	ElectricCar	(multilevel).	Each	level	adds	one	field	and	one	method.	Create	an	ElectricCar	and call all methods
class Vehicle{
	String brand="tata";
	void wheel() {
		System.out.println("Every vehicle has a wheel");
	}
}
class Car extends Vehicle{
	String model="nexon";
	void wheels() {
		System.out.println("Every car has a four wheel");
	}
}
class ElectricCar extends Car{
	int batteryW=56;
	void Electric() {
		System.out.println("It runs through electric");
	}
}
public class Practice2 {

	public static void main(String[] args) {
		ElectricCar E=new ElectricCar();
	 System.out.println(E.brand);
	 E.wheel();
	 E.wheels();
	 E.Electric();
	 
		
	}

}

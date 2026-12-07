package com.vol2.objectorientedsaga;
class Shape{
	void draw() {
		System.out.print("draw a shape");	}
}
class Circle extends Shape{
	
	void draw() {
		System.out.print("draw a circle");
	}
}
class Square extends Shape{
	void draw() {
		System.out.print("drwa a square");
	}
}
public class Polymorphism2Demo {

	public static void main(String[] args) {
		Square s;
		s=new Square();
		s.draw();
		
	}

}

package com.vol1.thesyntaxfoundation.Practice;
//Write	an	overloaded	method	area()	for	a	circle	(radius)	and	a	rectangle	(length,	width).


public class Problem6 {
	static double area(double radius) {
		return(3.14*radius*radius);
	}
  static double area(double length,double breadth) {
	  return(length*breadth);
  }

	public static void main(String[] args) {
		System.out.println("Area of a circle:"+area(15));
		System.out.println("Area of a rectangle:"+area(12,12));

	}

}

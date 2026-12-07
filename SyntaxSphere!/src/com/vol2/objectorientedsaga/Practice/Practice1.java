package com.vol2.objectorientedsaga.Practice;
//Create	a	class	Rectangle	with	private	length	and	width,	a	constructor,	getters,	and	methods	area()	and	perimeter().
class Rectangle{
	
	private double length;
	private double breadth;
	
	//constrcutor

	Rectangle(double length,double breadth){
	this.length=length;
	this.breadth=breadth;
	
}
	
	//getter 
	public double getlength(){
		return length;
	}
	
	public double getbreadth(){
		return breadth;
	}
	public double getArea(){
		return (length*breadth);
	}
	public double getPerimeter(){
		return (2*length+breadth);
	}
	



public class Pratice1 {
//setter
	public static void main(String[] args) {
	 Rectangle r=new Rectangle(10,5);
	 System.out.println("Length:"+r.getlength());
	 System.out.println("Breadth:"+r.getbreadth());
	 System.out.println("Area:"+r.getArea());
	 System.out.println("PErimter:"+r.getPerimeter());
	}

}}

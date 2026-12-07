package com.vol2.objectorientedsaga;
class Banking{
	private double Salary;
	//set method
	public void setSalary(double d) {
		if(d>0) {
		this.Salary=d;}
		else {
			System.out.println("invalid salary");
	}}
	//get method
	public  double getSalary() {
		return Salary;
	}}

public class EncapsulationDemo {

	public static void main(String[] args) {
		Banking b=new Banking();
		b.setSalary(34000.78);
		
		System.out.print("Salary"+b.getSalary());

	} 

	

}

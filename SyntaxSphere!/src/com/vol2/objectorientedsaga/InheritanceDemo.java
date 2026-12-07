package com.vol2.objectorientedsaga;
//Single inheritance
class Divya{
	void eat() {
		System.out.println("she is eating");
	}
	void study() {
		System.out.println("she is studing");
	}
}
class Renuka extends Divya{
	void sleep() {
		System.out.println("She is sleeping");
	}
}
public class InheritanceDemo {

	public static void main(String[] args) {
		Renuka r=new Renuka();
		r.study();
		r.sleep();

	}

}

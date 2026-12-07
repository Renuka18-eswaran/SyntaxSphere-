package com.vol2.objectorientedsaga;
class Grandfather{
	void property() {
		System.out.println("gf has a property");
	}
}
class Father extends Grandfather{
	void business() {
		System.out.println("father runs  business");
	}
}
class Son extends Father{
	void job() {
		System.out.println("son has a job");
	}
}

public class MultilevelDemo {

	public static void main(String[] args) {
		Son s=new Son();
		s.job();
		s.property();
		s.business();

	}

}

package com.vol2.objectorientedsaga;
//superclass
class Business{
	void Dairy() {
		System.out.println("Our business");
	}
}
//subclass
class Profit extends Business {
	void SavesMoney() {
		System.out.println("it gives profit");}
	}
//subclass
class Loss extends Business{
	void loseMOney() {
		System.out.println("it gives loss");
	}
}
public class Hierachical {

	public static void main(String[] args) {
		Profit p=new Profit();
		p.Dairy();
		p.SavesMoney();

	}

}

package com.vol2.objectorientedsaga;
import java.util.Scanner;
public class oopsdemo {
	Scanner sc=new Scanner(System.in);
	String str=sc.nextLine();{
	//A	class	is	a	blueprint	or	template.	An	object	is	a	real	instance	created	from	that	blueprint.	A	class	describes field and methods.
	
	if(str.equals("Class")) {
		System.out.print("blueprint of a object");
	}
	 if(str.equals("object")) {
		System.out.print("instance of a class");
	}
	 //Wrapping	data	(fields)	and	the	methods	that	work	on	that	data	into	one	unit,	and	restricting	direct	access	to data.

	 if(str.equals("Encapsulation")) {
		System.out.print("wrapping methods and data");
		
		//Definition.	A	mechanism	where	one	class	(the	child	/	subclass)	acquires	the	fields	and	methods	of	another	class	(the parents / superclass) using keywords extends.

		if(str.equals("inheritance")) {
			System.out.print("inherited from parent class");
			
			//Definition.	“Many	forms.”	The	same	method	name	behaves	differently	depending	on	context.

			if(str.equals("polymorphism")) {
				System.out.print("one forms different types");
			}
			
			//Definition.	Abstraction	means	exposing	only	the	essential	behaviour	and	hiding	the	implementation	details

			if(str.equals("Abstarction")) {
				System.out.print("show useful,hiding uncessary");
			}
		
		}}}}

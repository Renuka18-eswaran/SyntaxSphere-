package com.vol2.objectorientedsaga.Practice;
//see the output
class	P	{
	void	show()	{
		System.out.println("P");
	}	}

class	Q	extends	P	{
	void	show()	{
		System.out.println("Q");	}	}




public class Practice5 {

	public static void main(String[] args) {
		// {	public	static	void	main(String[]	a)	
			P	p	=	new	Q();	
		p.show();	}	

	}



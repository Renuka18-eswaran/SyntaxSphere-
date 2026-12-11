package com.vol3.beyondthebasics;
//try-code that cause exception
//catch-code that handles exception
public class ExceptionHandling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        
         try {
        	 int[] numbers= {10,20,30};
        	 System.out.println(numbers[1]);
        	 
        	 int result=10/0;
        	 System.out.println(result);     
        	 }
	
	    catch(ArithmeticException e) {
		System.out.println("no cannot  be divided by zero");
		}
 //multiple catch(different expressions        
         catch(ArrayIndexOutOfBoundsException e) {
        	 System.out.println("Invalid array index");
         }
     //finally-always execute cleanup code    
        finally{System.out.println("program completed");
        }
        }
}

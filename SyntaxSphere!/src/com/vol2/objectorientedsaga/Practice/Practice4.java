package com.vol2.objectorientedsaga.Practice;
//	Create	interfaces	Printable	and	Scannable	and	a	class	MultiFunctionPrinter	that	implements	both.

// First interface
interface Printable {

    void print();
}

// Second interface
interface Scannable {

    void scan();
}

// Class implementing both interfaces
class MultiFunctionPrinter implements Printable, Scannable {

    @Override
    public void print() {
        System.out.println("Printer is printing documents");
    }

    @Override
    public void scan() {
        System.out.println("Printer is scanning documents");
    }
}

// Main class
public class Practice4 {

    public static void main(String[] args) {

        MultiFunctionPrinter m = new MultiFunctionPrinter();

        m.print();
        m.scan();
    }
}



package com.vol2.objectorientedsaga;

interface Payment {
    void pay();
}

class GooglePay implements Payment {

    public void pay() {
        System.out.println("Payment through Google Pay");
    }
}

class PhonePe implements Payment {

    public void pay() {
        System.out.println("Payment through PhonePe");
    }
}

public class Interfaces {

    public static void main(String[] args) {

        GooglePay g = new GooglePay();
        PhonePe p = new PhonePe();

        g.pay();
        p.pay();
    }
}
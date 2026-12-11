package com.vol3.beyondthebasics;

//Interface
interface OrderInfo {

 void displayInfo();

}

//Enum: Defines a fixed set of named constants.
enum OrderStatus implements OrderInfo {

 PLACED("Order Placed"),
 SHIPPED("Order Shipped"),
 DELIVERED("Order Delivered"),
 CANCELLED("Order Cancelled");

 // Instance variable
 String message;

 // Enum Constructor:
 // Used to initialize values associated with enum constants.
 OrderStatus(String message) {
     this.message = message;
 }

 // Interface method implementation
 public void displayInfo() {
     System.out.println(message);
 }
}

public class Enumeration {

 public static void main(String[] args) {

     // 1. Creating an Enum reference
     // Enum constants are accessed using the enum name.
     OrderStatus status = OrderStatus.SHIPPED;

     System.out.println("Current Status: " + status);


     // 2. Enum with Constructor and Method
     status.displayInfo();


     // 3. values()
     // Returns all constants present in the enum.
     System.out.println("\nAll Order Status:");

     for (OrderStatus s : OrderStatus.values()) {
         System.out.println(s);
     }


     // 4. valueOf()
     // Returns an enum constant using its exact name.
     OrderStatus result = OrderStatus.valueOf("DELIVERED");

     System.out.println("\nValueOf: " + result);


     // 5. ordinal()
     // Returns the zero-based position of an enum constant.
     System.out.println("Ordinal: " + result.ordinal());


     // 6. Enum vs String
     // Enum accepts only predefined constants.
     // String can store any text.
     String customStatus = "PROCESSING";

     System.out.println("String Status: " + customStatus);


     // 7. Enum cannot be instantiated using new.
     // OrderStatus s = new OrderStatus(); // Compilation error

 }
}
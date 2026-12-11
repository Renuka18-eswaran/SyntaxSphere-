package com.vol3.beyondthebasics;

import java.lang.annotation.*;

//1. Custom Annotation
//Definition: An annotation created by programmers
//to provide their own metadata.

@Retention(RetentionPolicy.RUNTIME)
//Definition: Makes annotation available at runtime.

@Target(ElementType.TYPE)
//Definition: Specifies that this annotation
//can be applied to classes and interfaces.

@interface StudentInfo{

 String name();
 int age();

}

//2. Functional Interface
//Definition: An interface intended to have
//exactly one abstract method.

@FunctionalInterface
interface StudentActivity {

 void study();

}


//Parent Class
class Person {

 void display() {
     System.out.println("Person Information");
 }

}


//3. Custom Annotation applied to Student class

@StudentInfo(name = "Renuka", age = 20)

class Studant extends Person {


 // 4. Override Annotation
 // Definition: Indicates that a method overrides
 // a method from its parent class.

 @Override
 void display() {

     System.out.println("Student Information");

 }


 // 5. Deprecated Annotation
 // Definition: Marks a method as outdated
 // and not recommended for new code.

 @Deprecated
 void oldMethod() {

     System.out.println("Old Student Method");

 }


 void newMethod() {

     System.out.println("New Student Method");

 }

}


public class Annotations {


 // 6. SuppressWarnings Annotation
 // Definition: Suppresses specified compiler warnings.

 @SuppressWarnings({"deprecation", "unchecked"})

 public static void main(String[] args) {


     // Creating Student Object

     Studant s = new Studant();

     s.display();

     s.oldMethod();

     s.newMethod();


     // 7. Functional Interface Implementation
     // Lambda expression provides implementation
     // for the single abstract method.

     StudentActivity activity = () -> {

         System.out.println("Student is learning Java");

     };

     activity.study();


     // 8. Reading Custom Annotation using Reflection

     StudentInfo info =
             Student.class.getAnnotation(StudentInfo.class);

     System.out.println("\nStudent Details");

     System.out.println("Name: " + info.name());

     System.out.println("Age: " + info.age());

 }

}

package com.vol2.objectorientedsaga.Practice;
//Write	an	abstract	class	Employee	with	an	abstract	calculateSalary().	Implement	FullTimeEmployee	and	PartTimeEmployee,

//store	them	in	an	Employee[]	and	print	each	salary.
// Abstract parent class
abstract class Employ {

    abstract double calculateSalary();
}

// Full-time employee
class FullTimeEmployee extends Employ {

    double monthlySalary = 30000;

    @Override
    double calculateSalary() {
        return monthlySalary;
    }
}

// Part-time employee
class PartTimeEmployee extends Employ {

    double hoursWorked = 80;
    double hourlyRate = 200;

    @Override
    double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
}

// Main class
public class Practice3{

    public static void main(String[] args) {

        // Employee array
        Employ[] employees = new Employ[2];

        employees[0] = new FullTimeEmployee();
        employees[1] = new PartTimeEmployee();

        // Print each employee salary
        for (int i = 0; i < employees.length; i++) {

            System.out.println(
                "Employee " + (i + 1) +
                " Salary: " + employees[i].calculateSalary()
            );
        }
    }
}

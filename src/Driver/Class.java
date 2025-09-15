package Driver;
import java.util.Scanner;
package com.mycompany.csc229_211review_lab02hw;


public class DriverClass {
    public static void main(String[] args) {


        Student std1 = new Student("James", (short)20);
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter GPA for " + std1.getName() + ": ");
        double gpa = scanner.nextDouble();
        std1.setGpa(gpa);
        System.out.println(std1);


        scanner.close();
    }
}


package Driver;

package com.mycompany.csc229_211review_lab02hw;


public class Student extends Person {
    private double gpa;
    private String address;


    public Student(String name, short age) {
        super(name, age);   // initialize name and age in Person
        this.gpa = 3.4;     // default GPA
        this.address = "Bryan Ln";  // default address
    }
    public Student() {
        super("", (short)0);
        this.gpa = 3.4;
        this.address = "Bryan Ln";
    }
    public double getGpa() {
        return gpa;
    }
    public void setGpa(double gpa) {
        this.gpa = gpa;
    }
    @Override
    public String getAddress() {
        return address;
    }
    @Override
    public void setAddress(String address) {
        this.address = address;
    }
    @Override
    public String toString() {
        return "Student{name='" + getName() + "', age=" + getAge() + ", gpa=" + gpa + ", address='" + address + "'}";
        // So basically professor I use the Student class and extends Person to inherit name and age fields
        // Added GPA and address fields specific to Student
        // Constructor calls super() to initialize inherited fields (At least I hope it did right)
        // Implements abstract methods getAddress() and setAddress() etc
        // Finally, toString() allows printing the student's info in a, I guess readable format
    }
}

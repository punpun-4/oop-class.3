/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop_exercise;

public class test {
    public static void main(String[] args) {

        Employee e1 = new Employee("Ata", 1000);
        e1.printInfo();

        Employee e2 = new Employee("Essa", 500);
        e2.printInfo();

        Employee e3 = new Employee();
        e3.setName("Kamal");
        // if you want: e3.setSalary(280);
        e3.printInfo();

        // Example of using getters
        System.out.println("Name of e1 is: " + e1.getName());
        System.out.println("Salary of e1 is: " + e1.getSalary());
    }
    
}

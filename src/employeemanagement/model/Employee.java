/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package employeemanagement.model;

/**
 *
 * @author Tultuli
 */
public class Employee {
   private int ID;
   private String LastName;
   private String FirstName;
   private String Designation;
   private String Department;
   private double salary;
   
   public Employee(){
   
     }

    public Employee(int ID, String LastName, String FirstName, String Designation, String Department, double salary) {
        this.ID = ID;
        this.LastName = LastName;
        this.FirstName = FirstName;
        this.Designation = Designation;
        this.Department = Department;
        this.salary = salary;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getLastName() {
        return LastName;
    }

    public void setLastName(String LastName) {
        this.LastName = LastName;
    }

    public String getFirstName() {
        return FirstName;
    }

    public void setFirstName(String FirstName) {
        this.FirstName = FirstName;
    }

    public String getDesignation() {
        return Designation;
    }

    public void setDesignation(String Designation) {
        this.Designation = Designation;
    }

    public String getDepartment() {
        return Department;
    }

    public void setDepartment(String Department) {
        this.Department = Department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{" + "ID=" + ID 
                + ", LastName=" + LastName 
                + ", FirstName=" + FirstName 
                + ", Designation=" + Designation 
                + ", Department=" + Department 
                + ", salary=" + salary + '}';
        }
   
   }

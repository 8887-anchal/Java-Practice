package com.java;

class employee{
    int salary;
    String name;
    public int getsalary(){
        this.salary=salary;
        return salary;
    }
    public String getName(){
        this.name=name;
        return name;
    }
    public void setName(String name){
        System.out.println("Employee name is"+name);
    }
    public void setSalary(int salary){
        System.out.println("Employee name is "+salary);
    }

}
public class Main21 {
    public static void main(String [] args){
        employee e1=new employee();
        employee e2=new employee();
        employee e3=new employee();
        e1.salary=20000;
        System.out.println(e1.getsalary());
        e2.salary=30000;
        System.out.println(e2.getsalary());
        e3.salary=40000;
        System.out.println(e3.getsalary());
        e1.name="johan";
        System.out.println(e1.getName());
        e2.name="rohan";
        System.out.println(e2.getName());
        e3.name="mohan";
        System.out.println(e3.getName());
      //  e1.getsalary();
        e2.getsalary();
        e3.getsalary();
        e1.getName();
        e2.getName();
        e3.getName();
        e1.setName("Anchal");
        e1.setSalary(10000);
    }
}

package com.java;

//oops class and object
class  Student {
    String name;
    int marks;

    public void getinfo() {
        System.out.println("Enter your name:" + this.name);
        System.out.println("get your marks:" + this.marks);
    }

    public int setinfo(int marks) {
        this.marks = marks;
        return marks;
        //  System.out.println("get your marks");
    }
}
        public class Main18 {
    public static void main(String[] args){
        Student s1=new Student();
        s1.name="Anchal";
        s1.marks=66;
        s1.getinfo();
        Student s2=new Student();
        s2.name="Shibu";
        s2.marks=88;
        s2.setinfo(22);
        s2.getinfo();

    }
}

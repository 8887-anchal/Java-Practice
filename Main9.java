package com.java;
class A {
    // public void math1() {
    public int b;


    // inheritance

        public void meth1(){
        System.out.println("method1 OF A");
    }

}
class B extends A{
    public void meth1(){
        System.out.println("method1 OF B");

    }

}
public class Main9 {
    public static void main(String[] args){
        B b=new B();
        A a=new A();
         a.meth1();
        b.meth1();
    }
}

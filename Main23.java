package com.java;

class Square{
    int a;
   // float b=3.14f;
    public void area(){
        System.out.println(a*a);
    }
    public void perimeter(){
        System.out.println(4*a);

    }
}
public class Main23 {
    public static void main(String [] args){
        Square s = new Square();
        s.a=5;
        s.area();
        s.perimeter();
    }
}

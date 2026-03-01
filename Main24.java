package com.java;

class rectongle{
    static int l=4;
  static  int w=5;
    public static void area(){
        System.out.println(l*w);
    }
    public static void perimeter(){
        System.out.println(2*(l+w));

    }
}

public class Main24 {
    public static void main(String [] args){
        rectongle rectongel = new rectongle();
        rectongle.area();
        rectongle.perimeter();
    }
}


package com.java;

//import java.security.PublicKey;

abstract class M1{
    //Abstract problem
    public  M1() {
        System.out.println("I am MAIN");
    }
    public  void say(){
        System.out.println("I am main");
    }
    abstract void said();
    abstract void said2();
}
class M0 extends M1{
    public void said(){
        System.out.println("I an MAIN0");
    }
    public void said2(){
        System.out.println("Hii,Good Morning");
    }
}
public class Main10 {
    public static void main(String[] args){
        M0 m = new M0();

      m.said();
      m.said2();
      m.say();
    }
}


package com.java;
//import java.sql.SQLOutput;

class myth extends Thread{
    public myth (String name){
        super(name);
    }
    public void run(){
      int i=11;
      while(i<5) {
          System.out.println("hii");
          i++;
      }
        }
}
public class Main13 {
    public static void main(String[] args){
        myth t = new myth("Anchal");
        t.start();
     //  int n=11;
        System.out.println("hii I am annu,my id is"+t.getId());
    }
}

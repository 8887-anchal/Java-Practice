package com.java;

class Animal {
    String eat;
    int leg;

 /*   Animal () {

        System.out.println("all things eat");

    } */





  Animal( String eat,int leg){
    this.eat=eat;
    this.leg=leg;
    System.out.println("I am eating "+eat);
      System.out.println("I have "+leg+" leg");


  }
}
public class Main19 {
    public static void main(String[] args){
        Animal animal = new Animal("monkey",2);
        System.out.println(animal.eat);
        System.out.println(animal.leg);



    }
}

package com.java;

 import java.util.Random;
 import java.util.Scanner;
public class Main8 {
    public static void main(String[] args){
     Scanner sc = new Scanner(System.in);
        System.out.println("choose rock0,paper1,scissor2:");
     int yournum=sc.nextInt();

     Random num=new Random();
   //  System.out.println("Enter computer number" );
     int computer=num.nextInt(3);
     if(yournum==computer){
         System.out.println("Drow");
     }
     else if((yournum==0&&computer==2)||(yournum==1&&computer==0)||(yournum==2&&computer==1)){
         System.out.println("you win");
     }
     else {
System.out.println("computer win");

     }
    System.out.println("computer choose" +computer);

    }
}

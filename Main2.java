package com.java;

import java.util.Scanner;

public class Main2 {
    public static void main(String [] args){

        Scanner s=new Scanner(System.in);
        System.out.println("Enter the first number:");
        int m1 =s.nextInt();
        System.out.println("Enter second number:");
        int m2 =s.nextInt();
        System.out.println("Enter third number:");
        int m3=s.nextInt();
        float avg=(m1+m2+m3)/3.0f;
        System.out.println("the avg is:"+avg);
        if(avg>40 && m1>=33 &&  m2>=33 && m3>=33){
            System.out.println("paas");
        }
        else{
            System.out.print("fail");
        }
    }
}

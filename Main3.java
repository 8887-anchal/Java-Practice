package com.java;

import java.util.Scanner;
public class Main3 {
    public static void main(String[] args){
     /*   float [] num ={33.5f,1.2f,1.1f,2.1f,12.1f};
        float sum=0;
        for(int i=0;i<4;i++){
        System.out.println(num[i]);
        }
        for(float element:sum) {

            sum = sum + element;
        }
            System.out.println(sum);

        int n=0;
        do{
            System.out.println(n);
            n++;
        }
        while(n<9);*/
      /*  int n=0;
        if(n%2!=0){
           for(n=0;n>100;n++) {
               System.out.println(n);
           }
        }*/
      //  int row=5;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the rows:");
        int row =sc.nextInt();
        for(int i=0;i<row;++i){
            for(int j=i;j<row;++j){
                System.out.print("*");
            }
            System.out.println();
        }


    }
}


package com.java;

import java.util.Scanner;
public class Main4 {
    static int AddNumber(int n){
        if(n!=0){
            return n+AddNumber(n-1);
        }
        else{
            return 0;
        }
    }
    public static void main(String[] args){
      /*  Scanner sc=new Scanner(System.in);
       System.out.println("Enter the row:");
        int row=sc.nextInt();
        for(int i =row;i>0;i--){
            for(int j=i;j<row;j++){
                System.out.print("*");
            }
            System.out.println();
        }*/
     /*  int i,j;
       j=0;
        int[] num={1,2,3,4,5,6,7,8,};
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the num:");
        i=sc.nextInt();
        if(i<=num[j]){
            System.out.println("Present");

        }
        else{
            System.out.print("Not present");
        }*/
      /*  int sum=0;
        int [] num={44,45,56,78,99};
        for(int i=0;i<num.length;i++){
            System.out.println(num[i]);
        }
        for(int element:num) {
            System.out.println(element);

            sum = sum + element;
        }
           System.out.println(sum);
           float avg=sum/5.0f;
          System.out.println(avg);*/
      /* int i,j,k;
         i=j=k=0;
        int [] num1={1,2,3,4,5};
        int [] num2={5,4,3,2,1};
        int [] sum=
        System.out.println(sum[k]);*/
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number:");
        int n=sc.nextInt();
        System.out.println("value:"+AddNumber(n));
 
		
	}
}

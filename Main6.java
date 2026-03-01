package com.java;

            import java.util.Scanner;
    public class Main6 {
        public static void main(String[] args) {
            System.out.println("Hello World");
            Scanner sc=new Scanner(System.in);
            System.out.println("number");
            int n=sc.nextInt();


            if((n%2!=0)||(n>=6&&n<=20)){
                System.out.println("Weird");
            }
            else {
                System.out.println("Not Weird");
            }

    }
}

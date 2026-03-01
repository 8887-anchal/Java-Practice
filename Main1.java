//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
package com.java;

// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter
//https://github.com/8887-anchal/8887-anchal.git
import java.util.Scanner;
public class Main1 {
    public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
        int day=sc.nextInt();
        switch(day){
            case 1-> System.out.println("Monday");
            case 2 -> System.out.println("Tuseday");
            case 3 -> System.out.println("wensday");
            case  4 -> System.out.println("thuseday");
            case 5  -> System.out.println("friday");
            case 6 -> System.out.println("satrday");
            case 7 -> System.out.println("sanday");
        }

    }
}

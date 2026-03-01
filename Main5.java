package com.java;

public  class Main5 {

    static int fabbi(int n) {
        if (n == 1) {
            return 0;
        }

        if (n == 2) {
            return 1;
        } else {
            return fabbi(n - 1) + fabbi(n - 1);
        }
    }
            public static void main(String[] args) {
      /*  Scanner sc=new Scanner(System.in);
        System.out.println("Enter number:");
        int n=sc.nextInt();
        for(int i=0;i<=10;i++){
            System.out.println(n*i);
        }*/
                // Scanner sc = new Scanner(System.in);
                //  System.out.println("Enter number:");
                //   int n = sc.nextInt();
                int result = fabbi(5);
                System.out.println("valu:" + fabbi(5));


    }
}
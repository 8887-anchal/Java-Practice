package com.java;

    interface Bicycle{
    int a=11;
        void run(int  inspeed);
        void stop(int dcspeed );
    }
    class avoncycle implements Bicycle{
        public void run(int inspeed) {


            System.out.println("Applying for run");
        }
        public void stop(int dcspeed){
        System.out.println("Applying for stop");
        }
    }
    public class Main11 {
    public static void main(String[] args){
        avoncycle cycle=new avoncycle();
        cycle.run(11);
        cycle.stop(1);
        System.out.println(cycle.a);
      //  System.out.println();
    }

}

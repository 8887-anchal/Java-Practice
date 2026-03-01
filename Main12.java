package com.java;

interface  phone{
    void call();
    void pic();
    interface smartphone extends phone{
        void game();
        void song();
    }
    class smart implements phone{
        public void call(){
            System.out.println("calling");
        }
        public void pic(){
            System.out.println("picture");
        }
        public void game(){
            System.out.println("gaming");
        }
        public void song(){
            System.out.println("songs");
        }

    }
}





public class Main12 {
    public static void main (String[] args){
        phone sc=new phone.smart() {
            @Override
            public void call() {
                System.out.println("calling2");
            }

        };
        phone.smart s = new phone.smart();
        s.call();
        s.pic();
       s.song();
       s.game();

    }
}

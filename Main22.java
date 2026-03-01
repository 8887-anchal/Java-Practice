package com.java;

class callphone{
    String ringing;
    String vibreting;
    public void ringing(){
        System.out.println("ringing.......");

    }
    public void vibreting(){
        System.out.println("vibreting........");
    }
}
public class Main22 {
    public static  void main(String [] args){
        callphone callphone = new callphone();
        callphone.ringing();
        callphone.vibreting();
    }


}

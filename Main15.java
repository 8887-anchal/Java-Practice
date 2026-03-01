package com.java;

//import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Main15 {
    public static void  main(String[] args){
        System.out.println(System.currentTimeMillis()/1000/3600/24/365);
        System.out.println(Long.MAX_VALUE);
        System.out.println(System.currentTimeMillis());
        System.out.println (Long.MIN_VALUE);
        System.out.println(System.currentTimeMillis());
        LocalDate date = LocalDate.now();
        System.out.println(date);
        LocalTime time = LocalTime.now();
        System.out.println(time);
        DateTimeFormatter d=DateTimeFormatter.ofPattern("dd-mm-yy");
        String mydate=d.format(date);
        System.out.println(mydate);
    //  Date d = new Date();
     //     System.out.println(d);
      //  System.out.println(date.getTime());
    }


    }


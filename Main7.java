package com.java;

    class empolyee {
        int id;
        String name;
        int age;

        public int getAge() {
            return age;
        }

        public int getId() {
            return id;
        }
        public void setId(int id){
            this.id=id;
        }

        public void empditail() {
            System.out.println("my id is" + id);
            System.out.println("my name" + name);
            System.out.println("my age" + age);
        }
    }
        public class Main7 {
            public static void main(String[] args) {
                System.out.println("about employee");
             //   empolyee annu = new empolyee();
                empolyee anchal = new empolyee();

              anchal.empditail();
               anchal .id = 11;
               System.out.println(anchal.getId());
                anchal.name = "Anchal";
                anchal.age = 20;
               System.out.println(anchal.id);
                System.out.println(anchal.name);
                System.out.println(anchal.age);

            //    annu.id = 12;
            //    annu.name = "Annu";
            //    annu.age = 22;

        }
    }
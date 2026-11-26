package OOPS;

public class Constructor {
    public static class Car{
        int seats;
        String name;
        double length;
        int price;
        Car(){  //default

        }
        Car(int x, String s ){   //default constructor
            price = x;
            name =s;
        }
        Car(String s, int x ){   //default constructor
            price = x;
            name =s;
        }
        // Car(int x, String s , double d){   //default constructor
        //     seats = x;
        //     name =s;
        //     length = d;
        // }
        void print(){
            System.out.println(price+ " "+name);
        }

    }
    // public static int max(int a, int b){
    //     return Math.max(a,b);
    // }
    // public static int max(int a, int b, int c){
    //     return Math.max(a,Math.max(b,c));
    // }
    public static void main(String[] args){
        Car c1 = new Car(1250000,"KIa ");
        // System.out.println(max(3,4,8));
        // Car c1 = new Car(5,"kia ", 9.8);
        // System.out.println(c1.name);
        c1.print();
        Car c2 = new Car("lord",456);
        c2.print();
        Car c3 = new Car();
        c3.name = "Honda";
    }
}

package OOPS;
class Cricketer{
    int runs;
    String name;
    double avg;
    // final String country = "India";
    static String country = "N2";
    void print(){
        System.out.println(runs+" "+name+" "+avg);
    }
    static void great(){
        System.out.println("I only believe in jassi bhai");
    }
}
public class FinalAndStatic {

    public static void main(String[] args){
        cricketer.great();
        System.out.println(cricketer.country);
        // Cricketer c1 = new Cricketer();
        // // c1.country = "England"; //error
        // // System.out.println(c1.country);
        Cricketer c2 = new Cricketer();
        // c1.country = "India";
        // System.out.println(c2.country);
        // c2.great();
        }
}

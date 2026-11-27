package OOPS;

class Fraction{
    int num;
    int dem;
    Fraction(int num, int dem){
        this.num = num;
        this.dem = dem;
    }
    void print(){
        System.out.println(num+"/"+dem);
    }
}

public class FractionClass {
    public static void main(String[] args){
        Fraction f1 = new Fraction(3,7);
        f1.print();
    }
}

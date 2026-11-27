package OOPS;
class Fraction{
    int num;
    int dem;
    Fraction(int num, int dem){
        this.num = num;
        this.dem = dem;
        simplify();
    }
    void print(){
        System.out.println(num+"/"+dem);
    }
    void add(Fraction f){
        num = num * f.dem + dem * f.num;
        dem = dem * f.dem;
        simplify();
    }
    void multiply(Fraction f){
        this.num = this.num * f.num;
        this.dem = this.dem * f.dem;
        simplify();
    }
    void divide(Fraction f){
        num = num * f.dem;
        dem = dem * f.num;
        simplify();
    }
    void simplify(){
        boolean isNegative = (num*dem <0) ? true : false;
        num = Math.abs(num);
        dem = Math.abs(dem);
        int gcd = hcf(num, dem);
        num = num/gcd;
        dem = dem/gcd;

        if(isNegative) num = -num;

    }
    int hcf(int a, int b){
        if(a==0) return b;
            return hcf(b%a, a);
    }
}
public class FractionClass {
    public static void main(String[] args){
        Fraction f1 = new Fraction(3,-7);
        // f1.print();
        Fraction f2 = new Fraction(7,3);
        // f1.add(f2);
        // f1.print();
        f1.multiply(f2);
        f1.print();
        Fraction f3 = new Fraction(-50,-100);
        f3.print();
    }
}

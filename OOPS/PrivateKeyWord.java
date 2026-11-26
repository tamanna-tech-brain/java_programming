package OOPS;
class Students{
        String name;  //null
        private int rno;  //0
        double cgpa; // 0.0
        // private
          void print(){     //getter
            System.out.println(name+" "+cgpa+ " "+rno);
        }
        // public void p(){
        //     print();
        // }
        int getRno(){    //getter
            return rno;
        }
        void setRno(int x){  //setter
            rno = x;
        }

    }
public class PrivateKeyWord { 
    public static void main(String[] args){
        Students s1 = new Students();
        s1.print();
        s1.cgpa = 8.9;
        s1.name = "priti";
        System.out.print(s1.getRno());
        s1.setRno(45);
        // // System.out.println(s1.cgpa);
        // s1.p();
        // s1.cgpa= 9.9;
        // s1.name = "priti";
        // s1.p();
        // Students s2 = new Students();
        // s2.p();
    }
}

package OOPS;

public class RevisionOOPS {
    private static class Pokemon{
        private int power;
        String type;

        Pokemon(String type, int power){
            this.power = power;
            this.type = type;
        }
        void print(){
            System.out.println(this.power+" "+this.type);
        }
        int getPower(){
            return power;
        }

    }
    public static void main(String[] args){
       Pokemon p1 = new Pokemon("Electric",70);
       p1.print();
       System.out.println(p1.getPower());
       final int x = 89;   // x can not be changed
    } 
}

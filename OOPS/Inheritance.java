package OOPS;
class Pok{
        int power;
        String type;

        Pok(String type, int power){
            this.power = power;
            this.type = type;
        }
        Pok(){

        }
        void print(){
            System.out.println(this.power+" "+this.type);
        }
    }
    class StrongPokemon extends Pok{
        int speed;
    }
    class LegendaryPokemon extends Pok{
        String ability;
    }
    class GodPokemon extends LegendaryPokemon{
        char tag;
    }
public class Inheritance {
    public static void main(String[] args){
        LegendaryPokemon mewtwo = new LegendaryPokemon();
        mewtwo.ability = "Pressure";
        Pok pikachu = new pok();
        GodPokemon dialga = new GodPokemon();
    }
}

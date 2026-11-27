package OOPS;
class Vehicles{
    int wheels;
    int speed;
    int seats;
}
class PowerVehicle extends Vehicles{
    int engine;
}
class AirCrafts extends PowerVehicle{
    int rotors;
}
class Animals{
    int size;
    boolean isVegetarian;
}
class Birds extends Animals{
    int maximumAltitude;
}
class AquaticAnimals extends Animals{
    int fins;
}
public class Inheritance2 {
    public static void main(String[] args){
        Vehicles cycle = new Vehicles();
    }
}

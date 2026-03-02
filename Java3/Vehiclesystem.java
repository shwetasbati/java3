class Vehicle{
    String type;
    Vehicle(){
        System.out.println("Vehicle is a default constructor");
    }
    Vehicle(String type){
        this.type=type;
        System.out.println("Vehicle Parameterized constructor");
    }
    void startEngine(){
        System.out.println("Vehicle Engine Startted");
    }
}
class Car extends Vehicle{
    Car(){
        super("Car");
        System.out.println("Car Constructor called");
    }
    void startEngine(){
        System.out.println("Car Engine Started with the keys");
    }
}
class Bike extends Vehicle{
    Bike(){
        super("Bike");
        System.out.println("Bike constructor called");
    }

    void startEngine(){
        System.out.println("Bike Engine Started with the key");
    }
}




public class Vehiclesystem {
    public static void main(String[] args) {
        Vehicle v1=new Car();
        v1.startEngine();
        System.out.println("    ");
        Vehicle v2=new Bike();
        v2.startEngine();

    }
    
}

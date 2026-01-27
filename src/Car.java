public class Car {

    public static final String brand = "Seat";
    public static String model= "León";
    public final int power;

    //Constructor
    public Car(int power) {
        this.power = power;
    }

    public static void brake(){
        System.out.println("El vehícle està frenant");
    }
    public void accelerate(){
        System.out.println("El vehicle està accelerant");
    }

}

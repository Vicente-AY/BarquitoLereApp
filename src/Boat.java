public class Boat {
    String name;
    String type;
    int passengerCapacity;
    int cargoCapacity;

    public void displayData(){
        System.out.println("Name: " + name);
        System.out.println("Type: " + type);
        System.out.println("PassengerCapacity: " + passengerCapacity);
        System.out.println("CargoCapacity: " + cargoCapacity);
    }

    public Boat(String name, String type, int passengerCapacity, int cargoCapacity){
        this.name = name;
        this.type = type;
        this.passengerCapacity = passengerCapacity;
        this.cargoCapacity = cargoCapacity;
    }

    public String getName(){
        return name;
    }
    public String getType(){
        return type;
    }
    public int getPassengerCapacity(){
        return passengerCapacity;
    }
    public int getCargoCapacity(){
        return cargoCapacity;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setType(String type){
        this.type = type;
    }
    public void setPassengerCapacity(int passengerCapacity){
        this.passengerCapacity = passengerCapacity;
    }
    public void setCargoCapacity(int cargoCapacity){
        this.cargoCapacity = cargoCapacity;
    }
}

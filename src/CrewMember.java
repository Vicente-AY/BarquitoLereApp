public abstract class CrewMember {
    int idNumber;
    int age;
    int timeInCompany;
    String name;
    String phone;
    Boat boat;

    public CrewMember(int idNumber, int age, int timeInCompany, String name, String phone, Boat boat){
        this.idNumber = idNumber;
        this.age = age;
        this.timeInCompany = timeInCompany;
        this.name = name;
        this.phone = phone;
        this.boat = boat;
    }

    public abstract void salary();

    public abstract void displayData();
}

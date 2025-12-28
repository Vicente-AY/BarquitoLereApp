public class FleetManager extends CrewMember implements GPSOperator{
    int fishWeight;
    int seaFoodWeight;
    final int baseSalary = 350_000_000;
    float seaFoodBonus;
    float fishBonus;
    float totalSalary;

    public void fishBonusCalculation(){
        fishBonus = fishWeight;
    }
    public void seaFoodBonusCalculation(){
        seaFoodBonus = seaFoodWeight * 2;
    }

    @Override
    public void salary(){
        totalSalary = baseSalary +  seaFoodBonus + fishBonus;
    }

    @Override
    public void displayData(){
        System.out.println("ID: " + idNumber);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Time in company: " + timeInCompany);
        System.out.println("Phone: " + phone);
        System.out.println("Boat: " + boat.getName());
        System.out.println("BaseSalary: " + baseSalary);
        System.out.println("TotalSalary: " + totalSalary);
        System.out.println("Fish Weight: " + fishWeight);
        System.out.println("Sea Food Weight: " + seaFoodWeight);
        System.out.println("Fish Bonus: " + fishBonus);
        System.out.println("Sea Food Bonus: " + seaFoodBonus);
    }

    @Override
    public void updatePosition(GPS gps) {
        System.out.println("Updating position");
        System.out.println("New X coordinates: " + gps.getxCoordinate());
        System.out.println("New Y coordinates: " + gps.getyCoordinate());
    }

    public FleetManager(int idNumber, int age, int timeInCompany, String name, String phone, Boat boat, int fishWeight, int seaFoodWeight){
        super(idNumber, age, timeInCompany, name, phone, boat);
        this.fishWeight = fishWeight;
        this.seaFoodWeight = seaFoodWeight;
        this.fishBonusCalculation();
        this.seaFoodBonusCalculation();
        this.salary();
    }
}

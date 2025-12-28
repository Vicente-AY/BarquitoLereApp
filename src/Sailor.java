public class Sailor extends CrewMember{
    int totalFishWeight;
    int baseSalary = 90_000;
    float totalSalary;
    float bonus;

    public void bonusCalculation(){
        if(totalFishWeight >= 1){
            bonus = baseSalary * 0.25f;
        }
    }

    @Override
    public void salary(){
        totalSalary = baseSalary + bonus;
    }

    @Override
    public void displayData(){
        System.out.println("ID: " + idNumber);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Time in company: " + timeInCompany);
        System.out.println("Phone: " + phone);
        System.out.println("Boat: " + boat.getName());
        System.out.println("Fish weight: " + totalFishWeight);
        System.out.println("BaseSalary: " + baseSalary);
        System.out.println("TotalSalary: " + totalSalary);
        System.out.println("Bonus: " + bonus);
    }

    public Sailor(int idNumber, int age, int timeInCompany, String name, String phone, Boat boat, int totalFishWeight) {
        super(idNumber, age, timeInCompany, name, phone, boat);
        this.totalFishWeight = totalFishWeight;
        this.baseSalary = baseSalary;
        this.bonusCalculation();
        this.salary();
    }
}

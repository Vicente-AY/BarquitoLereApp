public class Captain extends CrewMember implements GPSOperator{
    int expertiseHours;
    int baseSalary = 4_500_000;
    float totalSalary;
    float bonus;
    public void bonusCalculation(){
        if (expertiseHours >= 5000 &&  expertiseHours < 150_000) {
            bonus = baseSalary * 0.2f;
        }
        if (expertiseHours > 150_000 && expertiseHours < 300_000) {
            bonus = baseSalary * 0.4f;
        }
        if(expertiseHours > 300_000){
            bonus = baseSalary * 0.75f;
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
        System.out.println("Expertise: " + expertiseHours);
        System.out.println("Boat: " + boat.getName());
        System.out.println("BaseSalary: " + baseSalary);
        System.out.println("TotalSalary: " + totalSalary);
        System.out.println("Bonus: " + bonus);
    }

    @Override
    public void updatePosition(GPS gps){
        System.out.println("Updating position");
        System.out.println("New X coordinates: " + gps.getxCoordinate());
        System.out.println("New Y coordinates: " + gps.getyCoordinate());
    }

    public Captain(int idNumber, int age, int timeInCompany, String name, String phone, Boat boat, int expertiseHours){
        super(idNumber, age, timeInCompany, name, phone, boat);
        this.expertiseHours = expertiseHours;
        this.bonusCalculation();
        this.salary();
    }

    public int getIdNumber() {
        return idNumber;
    }
    public void setIdNumber(int idNumber) {
        this.idNumber = idNumber;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public int getTimeInCompany() {
        return timeInCompany;
    }
    public void setTimeInCompany(int timeInCompany) {
        this.timeInCompany = timeInCompany;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
    public Boat getBoat() {
        return boat;
    }
    public void setBoat(Boat boat) {
        this.boat = boat;
    }
    public float getTotalSalary() {
        return totalSalary;
    }
    public void setTotalSalary(float totalSalary) {
        this.totalSalary = totalSalary;
    }
    public float getBonus() {
        return bonus;
    }
    public void setBonus(float bonus) {
        this.bonus = bonus;
    }
    public int getExpertiseHours(){
        return expertiseHours;
    }
    public void setExpertiseHours(int expertiseHours) {
        this.expertiseHours = expertiseHours;
    }
    public int getBaseSalary() {
        return baseSalary;
    }
    public void setBaseSalary(int baseSalary) {
        this.baseSalary = baseSalary;
    }
}

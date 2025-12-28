import java.util.Scanner;

public class Menu {
    Boat georgia = new Boat("Georgia", "Barco", 250,  1500);
    Captain captain = new Captain(1, 54, 12, "Jose Ramiro", "652314520", georgia, 5800);
    FleetManager fleetManager = new FleetManager(2, 67, 6, "Ronnie James Dio", "123451666", georgia, 600, 150);
    GPS gps = new GPS("25", "42", "28/12/2025", "19:00", 28);
    Scanner sc = new Scanner(System.in);
    Sailor[] sailors  = new Sailor[7];

    public void menu(){
        while(true) {
            System.out.println("Menu");
            System.out.println("Enter your choice");
            System.out.println("1. Create Sailor crew");
            System.out.println("2. Show all Sailors data");
            int choice = sc.nextInt();
            switch(choice){
                case 1:
                    sailors[0] = new Sailor(3, 31, 3, "Vicente", "325698521", georgia, 0);
                    sailors[1] = new Sailor(4, 46, 5, "Goku", "111222333", georgia, 62);
                    sailors[2] = new Sailor(10, 14, 6, "Naruto Uzumaki", "444555666", georgia, 27);
                    sailors[3] = new Sailor(5, 21, 4, "Eren Yeager", "777888999", georgia, 19);
                    sailors[4] = new Sailor(6, 39, 5, "Nathan Drake", "123123123", georgia, 38);
                    sailors[5] = new Sailor(8, 26, 5, "Luke Skywalker", "987654321", georgia, 48);
                    sailors[6] = new Sailor(12, 75, 3, "Ozzy Osbourne", "555666777", georgia, 75);
                    System.out.println("Crew created successfully");
                    break;
                case 2:
                    System.out.println("Sailors data:");
                    for(int i = 0; i < sailors.length; i++){
                        sailors[i].displayData();
                        System.out.println("-----");
                    }
                    break;
                default:
                    break;
            }
        }
    }
}

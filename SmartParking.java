import java.util.Scanner;
public class SmartParking {
    static int totalSlots = 50;
    static int occupiedSlots = 0;
    static void vehicleEntry() {
        if (occupiedSlots < totalSlots) {
            occupiedSlots++;
            System.out.println("Vehicle parked successfully!");
            System.out.println("Allocated Slot: " + occupiedSlots);
        } else {
            System.out.println("Parking is Full!");
        }
    }
    static void vehicleExit() {
        if (occupiedSlots > 0) {
            occupiedSlots--;
            System.out.println("Vehicle exited successfully!");
        } else {
            System.out.println("Parking is Empty!");
        }
    }
    static void monitorParking() {
        System.out.println("Total Slots: " + totalSlots);
        System.out.println("Occupied Slots: " + occupiedSlots);
        System.out.println("Available Slots: " +
                           (totalSlots - occupiedSlots));
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n--- SMART PARKING SYSTEM ---");
            System.out.println("1. Vehicle Entry");
            System.out.println("2. Vehicle Exit");
            System.out.println("3. Monitor Parking");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    vehicleEntry();
                    break;
                case 2:
                    vehicleExit();
                    break;
                case 3:
                    monitorParking();
                    break;
                case 4:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        } while (choice != 4);
    }
}

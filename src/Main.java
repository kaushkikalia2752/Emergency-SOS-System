package src;


import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmergencyService service = new EmergencyService();

        while (true) {

            System.out.println("\n===== EMERGENCY SOS SYSTEM =====");

            System.out.println("1. Register Emergency Contact");
            System.out.println("2. Create SOS Alert");
            System.out.println("3. View Alert History");
            System.out.println("4. View Emergency Contacts");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter contact name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter phone number: ");
                    String phone = sc.nextLine();

                    service.registerContact(name, phone);

                    break;

                case 2:

                    System.out.print("Enter emergency message: ");
                    String message = sc.nextLine();

                    System.out.println("Select Severity:");
                    System.out.println("1. LOW");
                    System.out.println("2. MEDIUM");
                    System.out.println("3. HIGH");
                    System.out.println("4. CRITICAL");

                    System.out.print("Enter choice: ");

                    int level = sc.nextInt();

                    Severity severity;

                    if (level == 1) {
                        severity = Severity.LOW;
                    }
                    else if (level == 2) {
                        severity = Severity.MEDIUM;
                    }
                    else if (level == 3) {
                        severity = Severity.HIGH;
                    }
                    else if (level == 4) {
                        severity = Severity.CRITICAL;
                    }
                    else {
                        System.out.println("Invalid severity!");
                        break;
                    }

                    service.createSOS(message, severity);

                    break;

                case 3:

                    service.showAlertHistory();

                    break;

                case 4:

                    service.showContacts();

                    break;

                case 5:

                    System.out.println("Thank you for using Emergency SOS!");

                    sc.close();

                    return;

                default:

                    System.out.println("Invalid choice!");
            }
        }
    }

 
    
 }

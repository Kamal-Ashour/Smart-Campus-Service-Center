package backend;

import java.util.Scanner;

public class UI {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ServiceManager serviceManager = new ServiceManager();
        int choice;
        do {
            System.out.println("\n === === === CENTER SERVICE CAMPUS === === === ");
            System.out.println("1. Add New Normal Request ");
            System.out.println("2. Process Normal Request ");
            System.out.println("3. Display Normal Request ");
            System.out.println("4. Add Priority Request ");
            System.out.println("5. Process Priority Request ");
            System.out.println("6. Manage Deque");
            System.out.println("7. Undo Last Operation");
            System.out.println("8. Display Last Operation");
            System.out.println("9. Display System Statistics");
            System.out.println("0. Exit");
            System.out.println("=== === === === === === === === === === ===");
            System.out.print("Enter your choice: ");

            if (!input.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                input.nextLine();
                choice = -1;
                continue;
            }

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("=== === ===  Add New Normal Request === === ===");
                    serviceManager.addNormalRequest();
                    break;

                case 2:
                    System.out.println("=== === ===  Process Normal Request === === ===");
                    serviceManager.processNormalRequest();
                    break;

                case 3:
                    System.out.println("=== === ===  Display Normal Request === === ===");
                    serviceManager.DisplayNormalRequest();
                    break;

                case 4:
                    System.out.println("=== === ===  Add Priority Request === === ===");
                    serviceManager.addPriorityRequest();
                    break;

                case 5:
                    System.out.println("=== === ===  Process Priority Request === === ===");
                    serviceManager.ProcessPriorityRequest();
                    break;

                case 6:
                    System.out.println("=== === === Manage Deque === === ===");
                    serviceManager.manageDeque();
                    break;

                case 7:
                    System.out.println("=== === === Undo Last Operation === === ===");
                    serviceManager.undoLastOperation();
                    break;

                case 8:
                    System.out.println("=== === === Display Last Operation === === ===");
                    serviceManager.displayLastOperation();
                    break;

                case 9:
                    System.out.println("=== === === Display System Statistics === === ===");
                    serviceManager.DisplaySystemStatistics();
                    break;

                default:
                    System.out.println("=== === Invalid Choice === |^_^| === ");

            }
        } while (0 != choice);
        input.close();
    }
}

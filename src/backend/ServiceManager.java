package backend;

import backend.Deque.Deque;
import backend.Model.Operation;
import backend.Model.ServiceRequest;
import backend.PriorityQueue.PriorityQueue;
import backend.SimpleQueue.SimpleQueue;
import backend.Stack.Stack;

import java.util.Scanner;

public class ServiceManager {
    Scanner input = new Scanner(System.in);
    private int priorityNormalRequest = -1;

    SimpleQueue<ServiceRequest> normalRequests;
    PriorityQueue<ServiceRequest> priorityRequests;
    Stack<Operation> operationHistory;
    Deque<ServiceRequest> deque;

    public ServiceManager() {
        normalRequests = new SimpleQueue<ServiceRequest>();
        priorityRequests = new PriorityQueue<ServiceRequest>();
        operationHistory = new Stack<Operation>();
        deque = new Deque<ServiceRequest>();
    }

    public void addNormalRequest() {
        System.out.print("Enter Student Name: ");
        String studentName = input.nextLine();
        if (studentName.isBlank()) {
            System.out.println("Student Name Must Not be Blank");
            System.out.println("======= Add Failed =======");
            return;
        }
        System.out.print("Enter Service Type: ");
        String service = input.nextLine();
        if (service.isBlank()) {
            System.out.println("Service Must Not be Blank");
            System.out.println("======= Add Failed =======");
            return;
        }
        System.out.print("Enter Description: ");
        String description = input.nextLine();
        if (description.isBlank()) {
            System.out.println("Description Must Not be Blank");
            System.out.println("======= Add Failed =======");
            return;
        }

        ServiceRequest serviceRequest = new ServiceRequest(studentName, service, priorityNormalRequest, description);
        normalRequests.enqueue(serviceRequest);
        Operation operation = new Operation("ADD_NORMAL", serviceRequest);
        operationHistory.push(operation);
        System.out.println("=== Add Normal Request Successfully ===");
    }

    public void processNormalRequest() {
        ServiceRequest processNormal = normalRequests.dequeue();
        if (processNormal == null) {
            System.out.println(" NO Normal Request to Process ");
        } else {
            System.out.println("Request Process Successfully ");
            System.out.println("Request ID:" + processNormal.getRequestID());
            System.out.println("Student Name:" + processNormal.getStudentName());
            System.out.println("Service Type:" + processNormal.getServiceType());
            System.out.println("Priority:" + processNormal.getPriority());

            Operation operation = new Operation("PROCESS_NORMAL", processNormal);

            operationHistory.push(operation);
        }
    }

    public void DisplayNormalRequest() {
        normalRequests.display();
    }

    public void addPriorityRequest() {
        System.out.print("Enter Student Name: ");
        String studentName = input.nextLine();
        if (studentName.isBlank()) {
            System.out.println("Student Name Must Not be Blank");
            System.out.println("======= Add Failed =======");
            return;
        }
        System.out.print("Enter Service Type: ");
        String service = input.nextLine();
        if (service.isBlank()) {
            System.out.println("Service Must Not be Blank");
            System.out.println("======= Add Failed =======");
            return;
        }
        System.out.print("Enter Description: ");
        String description = input.nextLine();
        if (description.isBlank()) {
            System.out.println("Description Must Not be Blank");
            System.out.println("======= Add Failed =======");
            return;
        }
        System.out.print("Enter Priority: ");
        if (!input.hasNextInt()) {
            System.out.println("Priority must be an integer");
            System.out.println("======= Add Failed =======");
            input.nextLine();
            return;
        }
        int priority = input.nextInt();
        if (priority < 1 || priority > 5) {
            System.out.println("Priority must be between 1 and 5");
            System.out.println("======= Add Failed =======");
            input.nextLine();
            return;
        }
        input.nextLine();
        ServiceRequest serviceRequest = new ServiceRequest(studentName, service, priority, description);

        priorityRequests.add(serviceRequest, priority);
        Operation operation = new Operation("ADD_PRIORITY", serviceRequest);
        operationHistory.push(operation);
        System.out.println("=== Add Priority Request Successfully ===");
    }

    public void ProcessPriorityRequest() {
        ServiceRequest ProcessPriority = priorityRequests.poll();
        if (ProcessPriority == null) {
            System.out.println(" NO Priority Request to Process ");
        } else {
            System.out.println("Request Process Successfully ");
            System.out.println("Request ID:" + ProcessPriority.getRequestID());
            System.out.println("Student Name:" + ProcessPriority.getStudentName());
            System.out.println("Service Type:" + ProcessPriority.getServiceType());
            System.out.println("Priority:" + ProcessPriority.getPriority());

            Operation operation = new Operation("PROCESS_PRIORITY", ProcessPriority);

            operationHistory.push(operation);
        }
    }

    public void addAtFront() {
        System.out.print("Enter Student Name: ");
        String studentName = input.nextLine();
        if (studentName.isBlank()) {
            System.out.println("Student Name Must Not be Blank");
            System.out.println("======= Add Failed =======");
            return;
        }
        System.out.print("Enter Service Type: ");
        String service = input.nextLine();
        if (service.isBlank()) {
            System.out.println("Service Must Not be Blank");
            System.out.println("======= Add Failed =======");
            return;
        }
        System.out.print("Enter Description: ");
        String description = input.nextLine();
        if (description.isBlank()) {
            System.out.println("Description Must Not be Blank");
            System.out.println("======= Add Failed =======");
            return;
        }
        ServiceRequest serviceRequest = new ServiceRequest(studentName, service, priorityNormalRequest, description);

        deque.addAtFirst(serviceRequest);

        Operation operation = new Operation("ADD_FRONT", serviceRequest);
        operationHistory.push(operation);
        System.out.println("=== Add At Front Successfully ===");
    }

    public void addAtRear() {
        System.out.print("Enter Student Name: ");
        String studentName = input.nextLine();
        if (studentName.isBlank()) {
            System.out.println("Student Name Must Not be Blank");
            System.out.println("======= Add Failed =======");
            return;
        }
        System.out.print("Enter Service Type: ");
        String service = input.nextLine();
        if (service.isBlank()) {
            System.out.println("Service Must Not be Blank");
            System.out.println("======= Add Failed =======");
            return;
        }
        System.out.print("Enter Description: ");
        String description = input.nextLine();
        if (description.isBlank()) {
            System.out.println("Description Must Not be Blank");
            System.out.println("======= Add Failed =======");
            return;
        }

        ServiceRequest serviceRequest = new ServiceRequest(studentName, service, priorityNormalRequest, description);

        deque.addAtLast(serviceRequest);
        Operation operation = new Operation("ADD_REAR", serviceRequest);
        operationHistory.push(operation);
        System.out.println("=== Add At Rear Successfully ===");

    }

    public void removeFromFront() {
        ServiceRequest removed = deque.removeAtFirst();
        if (removed != null) {
            Operation operation = new Operation("REMOVE_FRONT", removed);
            operationHistory.push(operation);
        }
    }

    public void removeFromRear() {
        ServiceRequest removed = deque.removeAtLast();
        if (removed != null) {
            Operation operation = new Operation("REMOVE_REAR", removed);
            operationHistory.push(operation);
        }
    }

    public void showDequeFront() {
        System.out.println("Front Request : \n" + deque.peek());
    }

    public void showDequeRear() {
        System.out.println("Rear Request : \n" + deque.peekLast());
    }

    public void displayDequeSize() {
        System.out.println("Total Requests in Deque: " + deque.getSize());
    }

    public void displayLastOperation() {
        if (operationHistory.isEmpty()) {
            System.out.println("No Operations Recorded Yet.");
        } else {
            System.out.println("Last Operation: " + operationHistory.peek());
        }
    }

    public void undoLastOperation() {

        if (operationHistory.isEmpty()) {
            System.out.println("No Operations Recorded Yet.");
            return;
        }

        Operation operation = operationHistory.pop();

        ServiceRequest service = operation.getServiceRequest();

        System.out.println("Undoing Operation: " + operation.getOperationType());

        switch (operation.getOperationType()) {

            case "ADD_NORMAL":
                normalRequests.remove(service);
                break;

            case "PROCESS_NORMAL":
                normalRequests.addFirst(service);
                break;

            case "ADD_PRIORITY":
                priorityRequests.remove(service);
                break;

            case "PROCESS_PRIORITY":
                priorityRequests.add(service, service.getPriority());
                break;

            case "ADD_FRONT":
                deque.removeAtFirst();
                break;

            case "ADD_REAR":
                deque.removeAtLast();
                break;

            case "REMOVE_FRONT":
                deque.addAtFirst(service);
                break;

            case "REMOVE_REAR":
                deque.addAtLast(service);
                break;

            default:
                System.out.println("Unknown Operation Type.");
                return;
        }
        System.out.println("Operation Undone Successfully.");
    }

    public void DisplaySystemStatistics() {
        System.out.println("Normal Requests: " + normalRequests.getSize());
        System.out.println("Priority Requests: " + priorityRequests.getSize());
        System.out.println("Deque Requests: " + deque.getSize());
        System.out.println("Operation History: " + operationHistory.getSize());
        int total = normalRequests.getSize() + priorityRequests.getSize() + deque.getSize();

        System.out.println("Total Requests: " + total);

    }

    public void manageDeque() {
        int choice;

        do {
            System.out.println("\n========== DEQUE MENU ==========");
            System.out.println("1. Add at Front ");
            System.out.println("2. Add at Rear ");
            System.out.println("3. Remove from Front ");
            System.out.println("4. Remove from Rear ");
            System.out.println("5. Display Deque Information");
            System.out.println("6. Exit ");
            System.out.println("==================================");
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
                    System.out.println("========== Add at Front ==========");
                    addAtFront();
                    break;

                case 2:
                    System.out.println("========== Add at Rear ==========");
                    addAtRear();
                    break;

                case 3:
                    System.out.println("========== Remove from Front ==========");
                    removeFromFront();
                    break;

                case 4:
                    System.out.println("========== Remove from Rear ==========");
                    removeFromRear();
                    break;

                case 5:
                    System.out.println("========== Display Deque Information ==========");
                    showDequeFront();
                    showDequeRear();
                    displayDequeSize();
                    break;
                default:
                    System.out.println("Invalid Choice ! |^_^| ");
            }
        } while (choice != 6);
    }
}

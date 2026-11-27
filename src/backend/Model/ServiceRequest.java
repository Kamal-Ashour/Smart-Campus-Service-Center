package backend.Model;

public class ServiceRequest {
    private static int Counter = 0;
    private int requestID;
    private String studentName;
    private String serviceType;
    private int priority;
    private String description;


    public ServiceRequest(String studentName, String serviceType, int priority, String description) {
        this.studentName = studentName;
        this.serviceType = serviceType;
        this.priority = priority;
        this.description = description;
        Counter++;
        this.requestID = Counter;
    }

    public static int getCounter() {
        return Counter;
    }

    public int getRequestID() {
        return requestID;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Request ID: " + requestID +
                "\nStudent Name: " + studentName +
                "\nService Type: " + serviceType +
                "\nPriority: " + priority +
                "\nDescription: " + description +
                "\n-------------------------------";
    }
}

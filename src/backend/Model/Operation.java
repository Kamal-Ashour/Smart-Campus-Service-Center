package backend.Model;

public class Operation {
    private String operationType;
    private ServiceRequest serviceRequest;

    public Operation(String operationType, ServiceRequest serviceRequest) {
        this.operationType = operationType;
        this.serviceRequest = serviceRequest;
    }

    public String getOperationType() {
        return operationType;
    }

    public ServiceRequest getServiceRequest() {
        return serviceRequest;
    }

    @Override
    public String toString() {
        return "Operation Type: " + operationType +
                ", Request ID: " + serviceRequest.getRequestID() +
                ", Student Name: " + serviceRequest.getStudentName();
    }
}

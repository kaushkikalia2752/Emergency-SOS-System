package src;

public class Alert {
    


    String message;
    Severity severity;

    public Alert(String message, Severity severity) {
        this.message = message;
        this.severity = severity;
    }

    public void displayAlert() {
        System.out.println("Message: " + message);
        System.out.println("Severity: " + severity);
    }
}



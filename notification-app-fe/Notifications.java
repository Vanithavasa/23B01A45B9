public class Notification {
    String id;
    String type;
    String message;
    String timestamp;

    public Notification(String id, String type, String message, String timestamp) {
        this.id = id;
        this.type = type;
        this.message = message;
        this.timestamp = timestamp;
    }

    public int getWeight() {
        switch (type) {
            case "Placement":
                return 3;
            case "Result":
                return 2;
            default:
                return 1; 
        }
    }

    @Override
    public String toString() {
        return type + " | " + message + " | " + timestamp;
    }
}
package Project;

public class AlredyExists extends RuntimeException {
    public AlredyExists(String message) {
        super(message);
    }
}

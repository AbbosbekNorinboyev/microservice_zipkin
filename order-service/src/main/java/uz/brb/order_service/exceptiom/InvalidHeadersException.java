package uz.brb.order_service.exceptiom;

public class InvalidHeadersException extends RuntimeException  {
    public InvalidHeadersException(String message) {
        super(message);
    }

    public InvalidHeadersException(String message, Throwable cause) {
        super(message, cause);
    }
}
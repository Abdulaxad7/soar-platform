package uz.example.handler.exeptions;

public class InsufficientProducts extends RuntimeException {
    public InsufficientProducts(String format) {
        super(format);
    }
}

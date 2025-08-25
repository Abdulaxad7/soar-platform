package uz.example.handler.exeptions;



public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(String e) {
        super(e);
    }
}

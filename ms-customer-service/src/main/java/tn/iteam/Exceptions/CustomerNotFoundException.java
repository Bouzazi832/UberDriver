package tn.iteam.Exceptions;

public class CustomerNotFoundException extends Throwable {
    public CustomerNotFoundException(String customerNotFound) {
        super(customerNotFound);
    }
}

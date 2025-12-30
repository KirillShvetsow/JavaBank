package exception;

public class InvalidPhoneNumberException extends RuntimeException {
    public InvalidPhoneNumberException(String phone) {
        super("Неверный формат номера телефона: " + phone);
    }
}

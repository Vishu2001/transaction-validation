package in.omnicard.transaction_validation.exception;

public class RuleViolationException extends RuntimeException {
    private final String errorCode;

    public RuleViolationException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public String getErrorCode() {
        return errorCode;
    }
}

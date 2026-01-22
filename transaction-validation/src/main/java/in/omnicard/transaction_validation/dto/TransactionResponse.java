package in.omnicard.transaction_validation.dto;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;

public class TransactionResponse {

    private String status;
    private ErrorResponse error;

    public TransactionResponse(){}

    public TransactionResponse(String status, ErrorResponse error) {
        this.status = status;
        this.error = error;
    }

    public static TransactionResponse allowed(){
        return new TransactionResponse("ALLOWED",null);
    }

    public static TransactionResponse blocked(String errorCode){
        return new TransactionResponse("BLOCKED",
                new ErrorResponse(errorCode,"Transaction blocked due to rule violation") {
                });
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public ErrorResponse getError() {
        return error;
    }

    public void setError(ErrorResponse error) {
        this.error = error;
    }
}

package in.omnicard.transaction_validation.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class TransactionRequest {

    @NotBlank(message = "User Id can not be blank")
    private String userId;

    @NotNull
    @DecimalMin(value = "0.01",message = "Amount must be greater than zero")
    private BigDecimal amount;

    @NotBlank(message = "Channel must not be null")
    private String channel;

    public TransactionRequest() {
    }

    public TransactionRequest(String userId, BigDecimal amount, String channel) {
        this.userId = userId;
        this.amount = amount;
        this.channel = channel;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }
}

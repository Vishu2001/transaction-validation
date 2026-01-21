package in.omnicard.transaction_validation.service.ruleengine.impl;

import in.omnicard.transaction_validation.dto.TransactionRequest;
import in.omnicard.transaction_validation.service.ruleengine.RuleValidator;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Optional;

@Component
public class MinAmountRuleValidator implements RuleValidator {

    private static final BigDecimal min_amount = new  BigDecimal("1");

    @Override
    public Optional<String> validate(TransactionRequest transactionRequest) {
        if(transactionRequest.getAmount().compareTo(min_amount) < 0){
            return Optional.of("MIN_TRANSACTION_AMOUNT_VIOLATION");
        }
        return Optional.empty();
    }
}

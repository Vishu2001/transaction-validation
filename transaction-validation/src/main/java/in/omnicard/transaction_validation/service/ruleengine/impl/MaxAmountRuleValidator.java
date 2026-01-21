package in.omnicard.transaction_validation.service.ruleengine.impl;

import in.omnicard.transaction_validation.dto.TransactionRequest;
import in.omnicard.transaction_validation.service.ruleengine.RuleValidator;
import org.hibernate.annotations.Cache;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Optional;

@Component
public class MaxAmountRuleValidator implements RuleValidator {
    @Override
    public Optional<String> validate(TransactionRequest transactionRequest) {
        if(transactionRequest.getAmount().compareTo(new BigDecimal("100000"))>0){
            return Optional.of("MAX_AMOUNT_EXCEEDED");
        }
        return Optional.empty();
    }
}

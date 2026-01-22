package in.omnicard.transaction_validation.service.impl;

import in.omnicard.transaction_validation.dto.TransactionRequest;
import in.omnicard.transaction_validation.entity.ValidationRule;
import in.omnicard.transaction_validation.entity.enums.RuleType;
import in.omnicard.transaction_validation.service.RuleValidator;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Optional;

@Component
public class MinAmountRuleValidator implements RuleValidator {

    @Override
    public Optional<String> validate(TransactionRequest transactionRequest,
                                     ValidationRule validationRule) {
        if(validationRule.getRuleType()!= RuleType.MIN_AMOUNT) {
            return Optional.empty();
        }
        BigDecimal min_amount = validationRule.getRuleValue();
        if(transactionRequest.getAmount().compareTo(min_amount) < 0){
            return Optional.of("MIN_TRANSACTION_AMOUNT_VIOLATION");
        }
        return Optional.empty();
    }
}

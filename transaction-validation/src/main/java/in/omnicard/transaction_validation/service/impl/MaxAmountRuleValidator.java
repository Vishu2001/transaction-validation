package in.omnicard.transaction_validation.service.impl;

import in.omnicard.transaction_validation.dto.TransactionRequest;
import in.omnicard.transaction_validation.entity.ValidationRule;
import in.omnicard.transaction_validation.entity.enums.RuleType;
import in.omnicard.transaction_validation.service.RuleValidator;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Optional;

@Component
public class MaxAmountRuleValidator implements RuleValidator {
    @Override
    public Optional<String> validate(TransactionRequest request, ValidationRule validationRule) {
        if(validationRule.getRuleType()!= RuleType.MAX_AMOUNT){
            return Optional.empty();
        }
        if(request.getAmount().compareTo(validationRule.getRuleValue())>0){
            return Optional.of("MAX_AMOUNT_EXCEEDED");
        }
        return Optional.empty();
    }
}

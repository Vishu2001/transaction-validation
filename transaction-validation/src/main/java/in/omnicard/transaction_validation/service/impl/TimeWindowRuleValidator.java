package in.omnicard.transaction_validation.service.impl;

import in.omnicard.transaction_validation.dto.TransactionRequest;
import in.omnicard.transaction_validation.entity.ValidationRule;
import in.omnicard.transaction_validation.entity.enums.RuleType;
import in.omnicard.transaction_validation.service.RuleValidator;
import org.springframework.stereotype.Component;

import java.time.LocalTime;
import java.util.Optional;

@Component
public class TimeWindowRuleValidator implements RuleValidator {

    private static final LocalTime DEFAULT_END_TIME = LocalTime.of(23,0);

    @Override
    public Optional<String> validate(
            TransactionRequest transactionRequest, ValidationRule validationRule) {
        if(validationRule.getRuleType()!= RuleType.TIME_WINDOW) {
            return Optional.empty();
        }
        int startHour = validationRule.getRuleValue().intValue();
        LocalTime START_TIME = LocalTime.of(startHour,0);
        LocalTime now  = LocalTime.now();
        if(now.isBefore(START_TIME) || now.isAfter(DEFAULT_END_TIME)) {
            return Optional.of("TRANSACTION_NOT_ALLOWED_AT_THIS_TIME");
        }
        return Optional.empty();
    }
}

package in.omnicard.transaction_validation.service.ruleengine.impl;

import in.omnicard.transaction_validation.dto.TransactionRequest;
import in.omnicard.transaction_validation.service.ruleengine.RuleValidator;
import org.springframework.stereotype.Component;

import java.time.LocalTime;
import java.util.Optional;

@Component
public class TimeWindowRuleValidator implements RuleValidator {
    private static final LocalTime START_TIME = LocalTime.of(11,0);
    private static final LocalTime END_TIME = LocalTime.of(12,0);

    @Override
    public Optional<String> validate(TransactionRequest transactionRequest) {
        LocalTime now  = LocalTime.now();
        if(now.isAfter(START_TIME) || now.isBefore(END_TIME)) {
            return Optional.of("TRANSACTION_NOT_ALLOWED_AT_THIS_TIME");
        }
        return Optional.empty();
    }
}

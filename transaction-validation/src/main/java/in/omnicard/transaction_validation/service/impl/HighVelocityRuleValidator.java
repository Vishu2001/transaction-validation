package in.omnicard.transaction_validation.service.impl;

import in.omnicard.transaction_validation.dto.TransactionRequest;
import in.omnicard.transaction_validation.entity.ValidationRule;
import in.omnicard.transaction_validation.entity.enums.RuleType;
import in.omnicard.transaction_validation.repository.TransactionLogRepository;
import in.omnicard.transaction_validation.service.RuleValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Optional;

@Component
public class HighVelocityRuleValidator implements RuleValidator {

    private static final int WINDOW_SECONDS = 1;


    private final TransactionLogRepository transactionLogRepository;

    public HighVelocityRuleValidator(TransactionLogRepository transactionLogRepository) {
        this.transactionLogRepository = transactionLogRepository;
    }


    @Override
    public Optional<String> validate(TransactionRequest transactionRequest, ValidationRule validationRule) {

        if(validationRule.getRuleType()!= RuleType.HIGH_VELOCITY) {
            return Optional.empty();
        }

        int MAX_TXN_COUNT = validationRule.getRuleValue().intValue();

        LocalDateTime now =  LocalDateTime.now();
        LocalDateTime windowStart =  now.minusMinutes(WINDOW_SECONDS);

        int txnCount = transactionLogRepository.
                countByUserIdAndTransactionTimeBetween(
                        transactionRequest.getUserId(), windowStart, now);

        if(txnCount >= MAX_TXN_COUNT) {
            return Optional.of("HIGH_VELOCITY_TRANSACTION_DETECTED");
        }
        return Optional.empty();
    }
}

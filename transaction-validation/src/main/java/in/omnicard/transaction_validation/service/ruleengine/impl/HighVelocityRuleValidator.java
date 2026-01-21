package in.omnicard.transaction_validation.service.ruleengine.impl;

import in.omnicard.transaction_validation.dto.TransactionRequest;
import in.omnicard.transaction_validation.repository.TransactionLogRepository;
import in.omnicard.transaction_validation.service.ruleengine.RuleValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Optional;

@Component
public class HighVelocityRuleValidator implements RuleValidator {
    private static final int MAX_TXN_COUNT = 2;
    private static final int WINDOW_MINUTES = 1;

    @Autowired
    private TransactionLogRepository transactionLogRepository;


    @Override
    public Optional<String> validate(TransactionRequest transactionRequest) {
        LocalDateTime now =  LocalDateTime.now();
        LocalDateTime windowStart =  now.minusMinutes(WINDOW_MINUTES);

        int txnCount = transactionLogRepository.
                findByUserIdAndTransactionTimeBetween(
                        transactionRequest.getUserId(),windowStart,now
                ).size();

        if(txnCount > MAX_TXN_COUNT) {
            return Optional.of("HIGH_VELOCITY_TRANSACTION_DETECTED");
        }
        return Optional.empty();
    }
}

package in.omnicard.transaction_validation.service.ruleengine.impl;

import in.omnicard.transaction_validation.dto.TransactionRequest;
import in.omnicard.transaction_validation.repository.TransactionLogRepository;
import in.omnicard.transaction_validation.service.ruleengine.RuleValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

@Component
public class DailyTransactionCountRuleValidator implements RuleValidator {

    private static final int DAILY_TRANSACTION_LIMIT = 10;

    @Autowired
    TransactionLogRepository transactionLogRepository;

    @Override
    public Optional<String> validate(TransactionRequest transactionRequest) {
        LocalDateTime startOfDay = LocalDate.now().atStartOfDay();
        LocalDateTime endOfDay = LocalDateTime.now();

        int count = transactionLogRepository.findByUserIdAndTransactionTimeBetween(
                transactionRequest.getUserId(), startOfDay, endOfDay).size();

        if(count > DAILY_TRANSACTION_LIMIT) {
            return Optional.of(String.format("Transaction count exceeds the limit of %s", DAILY_TRANSACTION_LIMIT));
        }

        return Optional.empty();
    }
}

package in.omnicard.transaction_validation.service.impl;

import in.omnicard.transaction_validation.dto.TransactionRequest;
import in.omnicard.transaction_validation.entity.ValidationRule;
import in.omnicard.transaction_validation.entity.enums.RuleType;
import in.omnicard.transaction_validation.repository.TransactionLogRepository;
import in.omnicard.transaction_validation.service.RuleValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

@Component
public class DailyTransactionCountRuleValidator implements RuleValidator {

    private final TransactionLogRepository transactionLogRepository;

    public DailyTransactionCountRuleValidator(TransactionLogRepository transactionLogRepository) {
        this.transactionLogRepository = transactionLogRepository;
    }

    @Override
    public Optional<String> validate(TransactionRequest request, ValidationRule validationRule) {
        if(validationRule.getRuleType()!= RuleType.DAILY_TRANSACTION_COUNT){
            return Optional.empty();
        }
        LocalDateTime startOfDay = LocalDate.now().atStartOfDay();
        LocalDateTime endOfDay = LocalDateTime.now();

        int count = transactionLogRepository.countByUserIdAndTransactionTimeBetween(
                request.getUserId(), startOfDay, endOfDay);

        int limit = validationRule.getRuleValue().intValue();

        if(count >= limit) {
            return Optional.of("Transaction count exceeds the limit");
        }

        return Optional.empty();
    }
}

package in.omnicard.transaction_validation.service.impl;

import in.omnicard.transaction_validation.dto.TransactionRequest;
import in.omnicard.transaction_validation.entity.TransactionLog;
import in.omnicard.transaction_validation.entity.ValidationRule;
import in.omnicard.transaction_validation.entity.enums.RuleType;
import in.omnicard.transaction_validation.repository.TransactionLogRepository;
import in.omnicard.transaction_validation.service.RuleValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

@Component
public class DailyTransactionAmountRuleValidator implements RuleValidator {




    private final TransactionLogRepository transactionLogRepository;

    public DailyTransactionAmountRuleValidator(TransactionLogRepository transactionLogRepository) {
        this.transactionLogRepository = transactionLogRepository;
    }

    @Override
    public Optional<String> validate(TransactionRequest transactionRequest, ValidationRule validationRule) {

        if(validationRule.getRuleType()!= RuleType.DAILY_TRANSACTION_AMOUNT){
            return Optional.empty();
        }

        LocalDateTime startTime = LocalDate.now().atStartOfDay();
        LocalDateTime endTime = LocalDateTime.now();

        BigDecimal dailyTotal = transactionLogRepository.findByUserIdAndTransactionTimeBetween(
                transactionRequest.getUserId(),startTime,endTime).stream()
                .map(TransactionLog::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal projectedTotal = dailyTotal.add(transactionRequest.getAmount());

        if(projectedTotal.compareTo(validationRule.getRuleValue()) > 0){
            return Optional.of("DAILY_TRANSACTION_AMOUNT_LIMIT_EXCEEDED");
        }

        return Optional.empty();
    }
}

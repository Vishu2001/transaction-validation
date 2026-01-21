package in.omnicard.transaction_validation.service.ruleengine.impl;

import in.omnicard.transaction_validation.dto.TransactionRequest;
import in.omnicard.transaction_validation.entity.TransactionLog;
import in.omnicard.transaction_validation.repository.TransactionLogRepository;
import in.omnicard.transaction_validation.service.ruleengine.RuleValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

@Component
public class DailyTransactionAmountRuleValidator implements RuleValidator {

    private static final BigDecimal DAILY_TRANSACTION_AMOUNT_LIMIT = new BigDecimal("100000");

    @Autowired
    private TransactionLogRepository transactionLogRepository;

    @Override
    public Optional<String> validate(TransactionRequest transactionRequest) {

        LocalDateTime startTime = LocalDate.now().atStartOfDay();
        LocalDateTime endTime = LocalDateTime.now();

        BigDecimal total = transactionLogRepository.findByUserIdAndTransactionTimeBetween(
                transactionRequest.getUserId(),startTime,endTime).stream()
                .map(TransactionLog::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        if(total.add(transactionRequest.getAmount()).compareTo(DAILY_TRANSACTION_AMOUNT_LIMIT) > 0) {
                return Optional.of("DAILY_TRANSACTION_AMOUNT_LIMIT EXCEEDED");
        }

        return Optional.empty();
    }
}

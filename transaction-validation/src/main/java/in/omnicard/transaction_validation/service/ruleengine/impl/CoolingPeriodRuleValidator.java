package in.omnicard.transaction_validation.service.ruleengine.impl;

import in.omnicard.transaction_validation.dto.TransactionRequest;
import in.omnicard.transaction_validation.entity.TransactionLog;
import in.omnicard.transaction_validation.repository.TransactionLogRepository;
import in.omnicard.transaction_validation.service.ruleengine.RuleValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
public class CoolingPeriodRuleValidator implements RuleValidator {

    private static final int COOLING_SECONDS = 30;

    @Autowired
    private TransactionLogRepository transactionLogRepository;

    @Override
    public Optional<String> validate(TransactionRequest transactionRequest) {
        List<TransactionLog> logs = transactionLogRepository.findByUserId(transactionRequest.getUserId());
        if (!logs.isEmpty()) {
            TransactionLog lastTransaction = logs.get(logs.size() - 1);

            long seconds = Duration.between(lastTransaction.getTransactionTime(), LocalDateTime.now()).getSeconds();
            if(seconds<COOLING_SECONDS) {
                return Optional.of("COOLING_PERIOD_VIOLATION");
            }

        }

        return Optional.empty();
    }
}

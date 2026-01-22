package in.omnicard.transaction_validation.service.impl;

import in.omnicard.transaction_validation.dto.TransactionRequest;
import in.omnicard.transaction_validation.entity.TransactionLog;
import in.omnicard.transaction_validation.entity.ValidationRule;
import in.omnicard.transaction_validation.entity.enums.RuleType;
import in.omnicard.transaction_validation.repository.TransactionLogRepository;
import in.omnicard.transaction_validation.service.RuleValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
public class CoolingPeriodRuleValidator implements RuleValidator {




    private final TransactionLogRepository transactionLogRepository;

    public CoolingPeriodRuleValidator(TransactionLogRepository transactionLogRepository) {
        this.transactionLogRepository = transactionLogRepository;
    }

    @Override
    public Optional<String> validate(TransactionRequest transactionRequest, ValidationRule validationRule) {

        if (validationRule.getRuleType() != RuleType.COOLING_PERIOD) {
            return Optional.empty();
        }

        long COOLING_SECONDS = validationRule.getRuleValue().longValue();

        return transactionLogRepository
                .findTopByUserIdOrderByTransactionTimeDesc(transactionRequest.getUserId())
                .map(lastTransaction->{

                    long secondsSinceLastTxn = Duration.between(lastTransaction.getTransactionTime()
                            , LocalDateTime.now()).getSeconds();

                    if(secondsSinceLastTxn < COOLING_SECONDS) {
                        return Optional.of("COOLING_PERIOD_VIOLATION");
                    }
                    return Optional.<String>empty();
                }).orElse(Optional.empty());

    }
}

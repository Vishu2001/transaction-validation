package in.omnicard.transaction_validation.service;

import in.omnicard.transaction_validation.dto.TransactionRequest;
import in.omnicard.transaction_validation.dto.TransactionResponse;
import in.omnicard.transaction_validation.entity.TransactionLog;
import in.omnicard.transaction_validation.entity.ValidationRule;
import in.omnicard.transaction_validation.entity.enums.RuleStatus;
import in.omnicard.transaction_validation.exception.RuleViolationException;
import in.omnicard.transaction_validation.repository.TransactionLogRepository;
import in.omnicard.transaction_validation.repository.ValidationRuleRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TransactionValidationService {

    private final ValidationRuleRepository validationRuleRepository;
    private final List<RuleValidator> ruleValidators;
    private final TransactionLogRepository transactionLogRepository;

    public TransactionValidationService(
            ValidationRuleRepository validationRuleRepository,
            List<RuleValidator> ruleValidators,
            TransactionLogRepository transactionLogRepository) {

        this.validationRuleRepository = validationRuleRepository;
        this.ruleValidators = ruleValidators;
        this.transactionLogRepository = transactionLogRepository;
    }

    public TransactionResponse validate(TransactionRequest request) {

        List<ValidationRule> activeRules =
                validationRuleRepository.findByStatus(RuleStatus.ACTIVE);

        for (ValidationRule rule : activeRules) {
            for (RuleValidator validator : ruleValidators) {

                Optional<String> error =
                        validator.validate(request, rule);

                if (error.isPresent()) {

                    saveLog(request, "BLOCKED", error.get());

                    throw new RuleViolationException(
                            error.get(),
                            "Transaction blocked due to rule violation"
                    );
                }
            }
        }

        saveLog(request, "ALLOWED", null);
        return TransactionResponse.allowed();
    }

    private void saveLog(TransactionRequest request,
                         String status,
                         String reason) {

        TransactionLog log = new TransactionLog(
                null,
                request.getUserId(),
                request.getAmount(),
                status,
                reason,
                LocalDateTime.now()
        );

        transactionLogRepository.save(log);
    }
}


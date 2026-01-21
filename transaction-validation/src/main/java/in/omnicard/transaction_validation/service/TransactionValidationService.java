package in.omnicard.transaction_validation.service;

import in.omnicard.transaction_validation.dto.TransactionRequest;
import in.omnicard.transaction_validation.dto.TransactionResponse;
import in.omnicard.transaction_validation.entity.TransactionLog;
import in.omnicard.transaction_validation.repository.TransactionLogRepository;
import in.omnicard.transaction_validation.service.ruleengine.RuleValidator;
import in.omnicard.transaction_validation.service.ruleengine.ValidationRuleEngine;
import jakarta.persistence.Access;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class TransactionValidationService {
    private final ValidationRuleEngine validationRuleEngine;

    private final TransactionLogRepository transactionLogRepository;


    public TransactionValidationService(ValidationRuleEngine validationRuleEngine,
                                        TransactionLogRepository transactionLogRepository) {
        this.validationRuleEngine = validationRuleEngine;
        this.transactionLogRepository = transactionLogRepository;
    }

    public TransactionResponse validate(TransactionRequest request) {
        List<String> errors = validationRuleEngine.validate(request);
        TransactionLog log = new TransactionLog(null,
                request.getUserId(),
                request.getAmount(),
                errors.isEmpty() ? "ALLOWED" : "BLOCKED",
                String.join(",",errors),
                LocalDateTime.now()
        );
        transactionLogRepository.save(log);
        if(!errors.isEmpty()) {
            return TransactionResponse.blocked(errors.get(0));
        }
        return TransactionResponse.allowed();
    }
}

package in.omnicard.transaction_validation.service;

import in.omnicard.transaction_validation.dto.TransactionRequest;
import in.omnicard.transaction_validation.entity.ValidationRule;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class ValidationRuleEngine {
    private final List<RuleValidator> ruleValidators;

    public ValidationRuleEngine(List<RuleValidator> ruleValidators) {
        this.ruleValidators = ruleValidators;
    }

    public List<String> validate(TransactionRequest transactionRequest, ValidationRule validationRule) {
        return ruleValidators.stream()
                .map(v->v.validate(transactionRequest,validationRule))
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.toList());

    }
}

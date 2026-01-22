package in.omnicard.transaction_validation.service;

import in.omnicard.transaction_validation.dto.TransactionRequest;
import in.omnicard.transaction_validation.entity.ValidationRule;

import java.util.Optional;


public interface RuleValidator {
    Optional<String> validate (TransactionRequest transactionRequest , ValidationRule  validationRule);
}

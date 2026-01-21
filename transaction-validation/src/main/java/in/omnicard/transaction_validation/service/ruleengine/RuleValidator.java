package in.omnicard.transaction_validation.service.ruleengine;

import in.omnicard.transaction_validation.dto.TransactionRequest;

import java.util.Optional;


public interface RuleValidator {
    Optional<String> validate (TransactionRequest transactionRequest);
}

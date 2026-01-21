package in.omnicard.transaction_validation.service.ruleengine.impl;

import in.omnicard.transaction_validation.dto.TransactionRequest;
import in.omnicard.transaction_validation.entity.enums.UserAccountStatus;
import in.omnicard.transaction_validation.repository.UserStatusRepository;
import in.omnicard.transaction_validation.service.ruleengine.RuleValidator;
import jakarta.persistence.Column;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class BlacklistedUserRuleValidator implements RuleValidator {

    @Autowired
    private UserStatusRepository userStatusRepository;


    @Override
    public Optional<String> validate(TransactionRequest transactionRequest) {
        return userStatusRepository.findById(transactionRequest.getUserId())
                .filter(user -> user.getStatus() == UserAccountStatus.BLACKLISTED)
                .map(user -> "USER_BLACKLISTED");

    }
}

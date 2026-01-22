package in.omnicard.transaction_validation.service.impl;

import in.omnicard.transaction_validation.dto.TransactionRequest;
import in.omnicard.transaction_validation.entity.ValidationRule;
import in.omnicard.transaction_validation.entity.enums.RuleType;
import in.omnicard.transaction_validation.entity.enums.UserAccountStatus;
import in.omnicard.transaction_validation.repository.UserStatusRepository;
import in.omnicard.transaction_validation.service.RuleValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class BlacklistedUserRuleValidator implements RuleValidator {


    private final UserStatusRepository userStatusRepository;

    public BlacklistedUserRuleValidator(UserStatusRepository userStatusRepository) {
        this.userStatusRepository = userStatusRepository;
    }


    @Override
    public Optional<String> validate(TransactionRequest transactionRequest, ValidationRule validationRule) {

        if(validationRule.getRuleType()!= RuleType.BLACKLISTED_USER) {
            return Optional.empty();
        }

        return userStatusRepository.findById(transactionRequest.getUserId())
                .filter(user -> user.getStatus() == UserAccountStatus.BLACKLISTED)
                .map(user -> "USER_BLACKLISTED");

    }
}

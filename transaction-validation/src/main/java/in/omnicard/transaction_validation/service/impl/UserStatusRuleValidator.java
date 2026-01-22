package in.omnicard.transaction_validation.service.impl;

import in.omnicard.transaction_validation.dto.TransactionRequest;
import in.omnicard.transaction_validation.entity.UserStatus;
import in.omnicard.transaction_validation.entity.ValidationRule;
import in.omnicard.transaction_validation.entity.enums.RuleType;
import in.omnicard.transaction_validation.entity.enums.UserAccountStatus;
import in.omnicard.transaction_validation.repository.UserStatusRepository;
import in.omnicard.transaction_validation.service.RuleValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class UserStatusRuleValidator implements RuleValidator {


    private final UserStatusRepository userStatusRepository;

    public UserStatusRuleValidator(UserStatusRepository userStatusRepository) {
        this.userStatusRepository = userStatusRepository;
    }

    @Override
    public Optional<String> validate(
            TransactionRequest transactionRequest, ValidationRule validationRule) {
        if(validationRule.getRuleType()!= RuleType.USER_STATUS) {
            return Optional.empty();
        }
        Optional<UserStatus> userStatus = userStatusRepository.findById(transactionRequest.getUserId());

        if(userStatus.isEmpty()) {
            return Optional.of("USER NOT FOUND");
        }
        if(userStatus.get().getStatus()!= UserAccountStatus.ACTIVE){
            return Optional.of("USER NOT ACTIVE");
        }
        return Optional.empty();
    }
}

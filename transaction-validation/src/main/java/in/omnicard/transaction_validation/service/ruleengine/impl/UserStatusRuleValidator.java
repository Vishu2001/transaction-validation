package in.omnicard.transaction_validation.service.ruleengine.impl;

import in.omnicard.transaction_validation.dto.TransactionRequest;
import in.omnicard.transaction_validation.entity.UserStatus;
import in.omnicard.transaction_validation.entity.enums.UserAccountStatus;
import in.omnicard.transaction_validation.repository.UserStatusRepository;
import in.omnicard.transaction_validation.service.ruleengine.RuleValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class UserStatusRuleValidator implements RuleValidator {

    @Autowired
    private UserStatusRepository userStatusRepository;

    @Override
    public Optional<String> validate(TransactionRequest transactionRequest) {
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

package in.omnicard.transaction_validation.service.impl;

import in.omnicard.transaction_validation.dto.TransactionRequest;
import in.omnicard.transaction_validation.entity.ValidationRule;
import in.omnicard.transaction_validation.entity.enums.ChannelType;
import in.omnicard.transaction_validation.entity.enums.RuleType;
import in.omnicard.transaction_validation.service.RuleValidator;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Optional;

@Component
public class ChannelLimitValidator implements RuleValidator {


    @Override
    public Optional<String> validate(TransactionRequest transactionRequest, ValidationRule validationRule) {

        if(validationRule.getRuleType()!= RuleType.CHANNEL_LIMIT) {
            return Optional.empty();
        }

        ChannelType requestChannel ;
        try {
            requestChannel = ChannelType.valueOf(transactionRequest.getChannel());
        }
        catch (IllegalArgumentException e) {
            return Optional.of("INVALID_CHANNEL_TYPE");
        }

        if(validationRule.getChannel()!=requestChannel) {
            return Optional.empty();
        }

        BigDecimal amount = transactionRequest.getAmount();
        BigDecimal limit = validationRule.getRuleValue();

        if(amount.compareTo(limit)>0) {
            return Optional.of("CHANNEL_LIMIT_EXCEEDED");
        }

        return Optional.empty();
    }
}

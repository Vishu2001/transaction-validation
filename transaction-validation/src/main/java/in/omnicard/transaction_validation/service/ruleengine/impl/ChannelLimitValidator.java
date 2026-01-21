package in.omnicard.transaction_validation.service.ruleengine.impl;

import in.omnicard.transaction_validation.dto.TransactionRequest;
import in.omnicard.transaction_validation.entity.enums.ChannelType;
import in.omnicard.transaction_validation.service.ruleengine.RuleValidator;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Optional;

@Component
public class ChannelLimitValidator implements RuleValidator {


    @Override
    public Optional<String> validate(TransactionRequest transactionRequest) {

        ChannelType channelType = ChannelType.valueOf(transactionRequest.getChannel());
        BigDecimal amount = transactionRequest.getAmount();

        BigDecimal limit;

        switch (channelType) {

            case UPI :
                limit = new BigDecimal("100000");
                break;

            case CARDS:
                limit = new BigDecimal("50000");
                break;

            case WALLET:
                limit = new BigDecimal("10000");
                break;

            default:
                return Optional.of("INVALID CHANNEL TYPE");
        }

        if (amount.compareTo(limit) > 0) {
            return Optional.of("CHANNEL LIMIT EXCEEDED");
        }

        return Optional.empty();
    }
}

package in.omnicard.transaction_validation.entity;

import in.omnicard.transaction_validation.entity.enums.ChannelType;
import in.omnicard.transaction_validation.entity.enums.RuleStatus;
import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table
public class ValidationRule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String ruleType;
    private BigDecimal ruleValue;

    @Enumerated(EnumType.STRING)
    private ChannelType channel;

    @Enumerated(EnumType.STRING)
    private RuleStatus status;

    public ValidationRule() {
    }

    public ValidationRule(Long id, String ruleType, BigDecimal ruleValue, ChannelType channel, RuleStatus status) {
        this.id = id;
        this.ruleType = ruleType;
        this.ruleValue = ruleValue;
        this.channel = channel;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRuleType() {
        return ruleType;
    }

    public void setRuleType(String ruleType) {
        this.ruleType = ruleType;
    }

    public BigDecimal getRuleValue() {
        return ruleValue;
    }

    public void setRuleValue(BigDecimal ruleValue) {
        this.ruleValue = ruleValue;
    }

    public ChannelType getChannel() {
        return channel;
    }

    public void setChannel(ChannelType channel) {
        this.channel = channel;
    }

    public RuleStatus getStatus() {
        return status;
    }

    public void setStatus(RuleStatus status) {
        this.status = status;
    }
}

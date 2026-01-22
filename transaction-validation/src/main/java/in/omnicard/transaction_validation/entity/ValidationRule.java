package in.omnicard.transaction_validation.entity;

import in.omnicard.transaction_validation.entity.enums.ChannelType;
import in.omnicard.transaction_validation.entity.enums.RuleStatus;
import in.omnicard.transaction_validation.entity.enums.RuleType;
import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table
public class ValidationRule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RuleType ruleType;


    private BigDecimal ruleValue;

    @Enumerated(EnumType.STRING)
    private ChannelType channel;

    @Enumerated(EnumType.STRING)
    private RuleStatus status;

    public ValidationRule() {
    }

    public ValidationRule(Long id, RuleType ruleType, BigDecimal ruleValue, ChannelType channel, RuleStatus status) {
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

    public RuleType getRuleType() {
        return ruleType;
    }

    public void setRuleType(RuleType ruleType) {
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

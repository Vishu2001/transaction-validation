package in.omnicard.transaction_validation.entity;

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
    private String channel;
    private String status;

}

package in.omnicard.transaction_validation.entity;


import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table
public class TransactionRule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userId;

    private BigDecimal amount;


    private String status;
    private String reasons;

    private LocalDateTime transactionTime;

}

package in.omnicard.transaction_validation.repository;

import in.omnicard.transaction_validation.entity.ValidationRule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ValidationRuleRepository extends JpaRepository<ValidationRule, Long> {

    List<ValidationRule> findByStatusAndChannel(String status, String channel);
    List<ValidationRule> findByStatus(String status);
}

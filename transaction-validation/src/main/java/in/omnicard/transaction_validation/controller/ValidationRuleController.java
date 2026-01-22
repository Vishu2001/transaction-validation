package in.omnicard.transaction_validation.controller;

import in.omnicard.transaction_validation.entity.ValidationRule;
import in.omnicard.transaction_validation.entity.enums.RuleStatus;
import in.omnicard.transaction_validation.repository.ValidationRuleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rules")
public class ValidationRuleController {
    @Autowired
    private ValidationRuleRepository validationRuleRepository;

    //Create or update Rule
    @PostMapping
    public ResponseEntity<ValidationRule> createOrUpdateValidationRule(@RequestBody ValidationRule validationRule) {
    ValidationRule savedRule = validationRuleRepository.save(validationRule);
        return ResponseEntity.ok().body(savedRule);
    }

    //Fetch All active rule
    @GetMapping
    public ResponseEntity<List<ValidationRule>> getActiveRules() {
        List<ValidationRule> savedRules = validationRuleRepository.findByStatus(RuleStatus.ACTIVE);
        return ResponseEntity.ok().body(savedRules);
    }

}

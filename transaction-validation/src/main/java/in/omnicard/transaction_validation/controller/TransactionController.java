package in.omnicard.transaction_validation.controller;

import in.omnicard.transaction_validation.dto.TransactionRequest;
import in.omnicard.transaction_validation.dto.TransactionResponse;
import in.omnicard.transaction_validation.entity.TransactionLog;
import in.omnicard.transaction_validation.entity.ValidationRule;
import in.omnicard.transaction_validation.repository.TransactionLogRepository;
import in.omnicard.transaction_validation.service.TransactionValidationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {



    @Autowired
    private TransactionValidationService transactionValidationService;
    @Autowired
    private TransactionLogRepository transactionLogRepository;


    //Validate Transaction
    @PostMapping("/validate")
    public ResponseEntity<?> validateTransaction(@RequestBody TransactionRequest transactionRequest) {

    TransactionResponse  transactionResponse = transactionValidationService.validate(transactionRequest);
    if("BLOCKED".equals(transactionResponse.getStatus())){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(transactionResponse);
    }
    return ResponseEntity.status(HttpStatus.OK).body(transactionResponse);
    }

    //Fetch all transactions of a user by its userId
    @GetMapping("/users/{userId}")
    public ResponseEntity<List<TransactionLog>> getUserTransactions(@PathVariable String userId) {
        List<TransactionLog> transactionLogs = transactionLogRepository.findByUserId(userId);
        return ResponseEntity.status(HttpStatus.OK).body(transactionLogs);
    }


}

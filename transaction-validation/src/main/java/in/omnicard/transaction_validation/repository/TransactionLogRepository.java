package in.omnicard.transaction_validation.repository;

import in.omnicard.transaction_validation.entity.TransactionLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TransactionLogRepository extends JpaRepository<TransactionLog,Long> {

    List<TransactionLog> findByUserId(String userId);



    List<TransactionLog> findByUserIdAndTransactionTimeBetween(
            String userId, LocalDateTime startTime, LocalDateTime endTime);
}

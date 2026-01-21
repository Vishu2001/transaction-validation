package in.omnicard.transaction_validation.repository;

import in.omnicard.transaction_validation.entity.UserStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserStatusRepository extends JpaRepository<UserStatus, String> {
}

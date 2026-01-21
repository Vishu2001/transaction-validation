package in.omnicard.transaction_validation.entity;

import in.omnicard.transaction_validation.entity.enums.UserAccountStatus;
import jakarta.persistence.*;

@Entity
@Table
public class UserStatus {

    @Id
    @Column(nullable = false)
    private String userId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserAccountStatus status;

    public UserStatus() {
    }

    public UserStatus(String userId, UserAccountStatus status) {
        this.userId = userId;
        this.status = status;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public UserAccountStatus getStatus() {
        return status;
    }

    public void setStatus(UserAccountStatus status) {
        this.status = status;
    }
}

package in.omnicard.transaction_validation.entity.enums;

public enum RuleType {
    MIN_AMOUNT,
    MAX_AMOUNT,

    DAILY_TRANSACTION_COUNT,
    DAILY_TRANSACTION_AMOUNT,

    COOLING_PERIOD,
    CHANNEL_LIMIT,

    USER_STATUS,
    TIME_WINDOW,
    HIGH_VELOCITY,

    BLACKLISTED_USER
}

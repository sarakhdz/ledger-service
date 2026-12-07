package io.github.sarakhdz.ledger.domain.account;

public enum EntryType {
    DEPOSIT,
    WITHDRAWAL,
    INTEREST;

    public boolean isMoneyIn() {
        return switch (this) {
            case DEPOSIT, INTEREST -> true;
            case WITHDRAWAL -> false;
        };
    }
}

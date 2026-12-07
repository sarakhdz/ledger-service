package io.github.sarakhdz.ledger.domain.account;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;


class EntryTypeTest {

    @Test
    void depositIsMoneyIn() {
        assertThat(EntryType.DEPOSIT.isMoneyIn()).isTrue();
    }

    @Test
    void withdrawalIsNotMoneyIn() {
        assertThat(EntryType.WITHDRAWAL.isMoneyIn()).isFalse();
    }

    @Test
    void interestIsMoneyIn() {
        assertThat(EntryType.INTEREST.isMoneyIn()).isTrue();
    }
}

package ma.mohammedyassine.bankaccountservice.repository;

import ma.mohammedyassine.bankaccountservice.model.AccountType;
import ma.mohammedyassine.bankaccountservice.model.BankAccount;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Date;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class BankAccountRepositoryTest {
    @Autowired private BankAccountRepository repository;

    @Test
    void persistsAndFindsBankAccountById() {
        BankAccount saved = repository.save(BankAccount.builder().id("TEST-1").createdAt(new Date())
                .balance(1500.0).currency("MAD").type(AccountType.CURRENT_ACCOUNT).build());

        assertThat(repository.findById(saved.getId())).contains(saved);
    }

    @Test
    void findsAccountsByCurrency() {
        repository.save(BankAccount.builder().id("MAD-1").balance(100.0).currency("MAD").type(AccountType.SAVING_ACCOUNT).build());
        repository.save(BankAccount.builder().id("EUR-1").balance(100.0).currency("EUR").type(AccountType.CURRENT_ACCOUNT).build());

        List<BankAccount> madAccounts = repository.findByCurrency("MAD");
        assertThat(madAccounts).extracting(BankAccount::getId).containsExactly("MAD-1");
    }
}

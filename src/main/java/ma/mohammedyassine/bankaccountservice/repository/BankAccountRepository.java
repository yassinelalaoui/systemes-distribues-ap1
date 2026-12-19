package ma.mohammedyassine.bankaccountservice.repository;

import ma.mohammedyassine.bankaccountservice.model.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;

@RepositoryRestResource(path = "bank-accounts", collectionResourceRel = "bankAccounts", excerptProjection = BankAccountSummary.class)
public interface BankAccountRepository extends JpaRepository<BankAccount, String> {
    List<BankAccount> findByCurrency(String currency);
}

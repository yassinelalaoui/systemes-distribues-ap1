package ma.mohammedyassine.bankaccountservice.repository;

import ma.mohammedyassine.bankaccountservice.model.AccountType;
import ma.mohammedyassine.bankaccountservice.model.BankAccount;
import org.springframework.data.rest.core.config.Projection;

@Projection(name = "summary", types = BankAccount.class)
public interface BankAccountSummary {
    String getId();
    double getBalance();
    String getCurrency();
    AccountType getType();
}

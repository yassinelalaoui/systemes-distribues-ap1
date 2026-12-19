package ma.mohammedyassine.bankaccountservice.config;

import ma.mohammedyassine.bankaccountservice.model.AccountType;
import ma.mohammedyassine.bankaccountservice.model.BankAccount;
import ma.mohammedyassine.bankaccountservice.model.Customer;
import ma.mohammedyassine.bankaccountservice.repository.BankAccountRepository;
import ma.mohammedyassine.bankaccountservice.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Date;

@Configuration
public class SeedData {
    @Bean
    CommandLineRunner seedDatabase(CustomerRepository customers, BankAccountRepository accounts) {
        return args -> {
            if (customers.count() > 0 || accounts.count() > 0) return;
            Customer amina = customers.save(Customer.builder().name("Amina El Idrissi").build());
            Customer yassine = customers.save(Customer.builder().name("Yassine Benali").build());
            Date now = new Date();
            accounts.save(BankAccount.builder().id("CA-001").createdAt(now).balance(12500.0).currency("MAD")
                    .type(AccountType.CURRENT_ACCOUNT).customer(amina).build());
            accounts.save(BankAccount.builder().id("SA-001").createdAt(now).balance(42000.0).currency("MAD")
                    .type(AccountType.SAVING_ACCOUNT).customer(amina).build());
            accounts.save(BankAccount.builder().id("CA-002").createdAt(now).balance(850.0).currency("EUR")
                    .type(AccountType.CURRENT_ACCOUNT).customer(yassine).build());
        };
    }
}

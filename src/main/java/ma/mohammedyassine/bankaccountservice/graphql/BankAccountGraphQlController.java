package ma.mohammedyassine.bankaccountservice.graphql;

import ma.mohammedyassine.bankaccountservice.dto.BankAccountRequest;
import ma.mohammedyassine.bankaccountservice.dto.BankAccountResponse;
import ma.mohammedyassine.bankaccountservice.model.BankAccount;
import ma.mohammedyassine.bankaccountservice.model.Customer;
import ma.mohammedyassine.bankaccountservice.repository.CustomerRepository;
import ma.mohammedyassine.bankaccountservice.service.BankAccountService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class BankAccountGraphQlController {
    private final BankAccountService accountService;
    private final CustomerRepository customerRepository;

    public BankAccountGraphQlController(BankAccountService accountService, CustomerRepository customerRepository) {
        this.accountService = accountService;
        this.customerRepository = customerRepository;
    }

    @QueryMapping
    public List<BankAccountResponse> accountList() { return accountService.findAll(); }

    @QueryMapping
    public BankAccountResponse bankAccount(@Argument String id) { return accountService.findById(id); }

    @QueryMapping
    public List<Customer> customers() { return customerRepository.findAll(); }

    @QueryMapping
    public Customer customer(@Argument Long id) {
        return customerRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Client introuvable : " + id));
    }

    @MutationMapping
    public BankAccountResponse addAccount(@Argument BankAccountRequest input) { return accountService.create(input); }

    @MutationMapping
    public BankAccountResponse updateAccount(@Argument String id, @Argument BankAccountRequest input) {
        return accountService.update(id, input);
    }

    @MutationMapping
    public Boolean deleteAccount(@Argument String id) {
        accountService.delete(id);
        return true;
    }

    @SchemaMapping(typeName = "BankAccount", field = "customer")
    public Customer customerForAccount(BankAccountResponse account) {
        return account.getCustomerId() == null ? null : customerRepository.findById(account.getCustomerId()).orElse(null);
    }

    @SchemaMapping(typeName = "Customer", field = "accounts")
    public List<BankAccount> accountsForCustomer(Customer customer) { return customer.getAccounts(); }
}

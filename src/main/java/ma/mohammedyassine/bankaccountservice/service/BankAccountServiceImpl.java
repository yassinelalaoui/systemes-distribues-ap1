package ma.mohammedyassine.bankaccountservice.service;

import ma.mohammedyassine.bankaccountservice.dto.BankAccountRequest;
import ma.mohammedyassine.bankaccountservice.dto.BankAccountResponse;
import ma.mohammedyassine.bankaccountservice.mapper.BankAccountMapper;
import ma.mohammedyassine.bankaccountservice.model.BankAccount;
import ma.mohammedyassine.bankaccountservice.model.Customer;
import ma.mohammedyassine.bankaccountservice.repository.BankAccountRepository;
import ma.mohammedyassine.bankaccountservice.repository.CustomerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class BankAccountServiceImpl implements BankAccountService {
    private final BankAccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final BankAccountMapper mapper;

    public BankAccountServiceImpl(BankAccountRepository accountRepository,
                                  CustomerRepository customerRepository,
                                  BankAccountMapper mapper) {
        this.accountRepository = accountRepository;
        this.customerRepository = customerRepository;
        this.mapper = mapper;
    }

    @Override @Transactional(readOnly = true)
    public List<BankAccountResponse> findAll() {
        return accountRepository.findAll().stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional(readOnly = true)
    public BankAccountResponse findById(String id) {
        return mapper.toResponse(requireAccount(id));
    }

    @Override
    public BankAccountResponse create(BankAccountRequest request) {
        BankAccount account = mapper.toEntity(request);
        if (account.getId() == null || account.getId().isBlank()) account.setId(UUID.randomUUID().toString());
        if (accountRepository.existsById(account.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Un compte avec cet identifiant existe déjà");
        }
        account.setCreatedAt(new Date());
        account.setCustomer(resolveCustomer(request.getCustomerId()));
        return mapper.toResponse(accountRepository.save(account));
    }

    @Override
    public BankAccountResponse update(String id, BankAccountRequest request) {
        BankAccount account = requireAccount(id);
        if (request.getBalance() != null) account.setBalance(request.getBalance());
        if (request.getCurrency() != null) account.setCurrency(request.getCurrency());
        if (request.getType() != null) account.setType(request.getType());
        if (request.getCustomerId() != null) account.setCustomer(resolveCustomer(request.getCustomerId()));
        return mapper.toResponse(accountRepository.save(account));
    }

    @Override
    public void delete(String id) {
        accountRepository.delete(requireAccount(id));
    }

    @Override @Transactional(readOnly = true)
    public List<BankAccountResponse> findByCurrency(String currency) {
        return accountRepository.findByCurrency(currency).stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    private BankAccount requireAccount(String id) {
        return accountRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Compte introuvable : " + id));
    }

    private Customer resolveCustomer(Long customerId) {
        if (customerId == null) return null;
        return customerRepository.findById(customerId).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Client introuvable : " + customerId));
    }
}

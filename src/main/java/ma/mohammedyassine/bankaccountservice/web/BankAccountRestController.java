package ma.mohammedyassine.bankaccountservice.web;

import ma.mohammedyassine.bankaccountservice.dto.BankAccountRequest;
import ma.mohammedyassine.bankaccountservice.dto.BankAccountResponse;
import ma.mohammedyassine.bankaccountservice.service.BankAccountService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/bank-accounts")
public class BankAccountRestController {
    private final BankAccountService accountService;

    public BankAccountRestController(BankAccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping
    public List<BankAccountResponse> list() { return accountService.findAll(); }

    @GetMapping("/{id}")
    public BankAccountResponse get(@PathVariable String id) { return accountService.findById(id); }

    @GetMapping("/currency/{currency}")
    public List<BankAccountResponse> byCurrency(@PathVariable String currency) {
        return accountService.findByCurrency(currency);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BankAccountResponse create(@RequestBody BankAccountRequest request) { return accountService.create(request); }

    @PutMapping("/{id}")
    public BankAccountResponse update(@PathVariable String id, @RequestBody BankAccountRequest request) {
        return accountService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) { accountService.delete(id); }
}

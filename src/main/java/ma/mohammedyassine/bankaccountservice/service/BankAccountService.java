package ma.mohammedyassine.bankaccountservice.service;

import ma.mohammedyassine.bankaccountservice.dto.BankAccountRequest;
import ma.mohammedyassine.bankaccountservice.dto.BankAccountResponse;

import java.util.List;

public interface BankAccountService {
    List<BankAccountResponse> findAll();
    BankAccountResponse findById(String id);
    BankAccountResponse create(BankAccountRequest request);
    BankAccountResponse update(String id, BankAccountRequest request);
    void delete(String id);
    List<BankAccountResponse> findByCurrency(String currency);
}

package ma.mohammedyassine.bankaccountservice.mapper;

import ma.mohammedyassine.bankaccountservice.dto.BankAccountRequest;
import ma.mohammedyassine.bankaccountservice.dto.BankAccountResponse;
import ma.mohammedyassine.bankaccountservice.model.BankAccount;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class BankAccountMapper {
    private final ModelMapper modelMapper = new ModelMapper();

    public BankAccount toEntity(BankAccountRequest request) {
        return modelMapper.map(request, BankAccount.class);
    }

    public BankAccountResponse toResponse(BankAccount account) {
        BankAccountResponse response = modelMapper.map(account, BankAccountResponse.class);
        if (account.getCustomer() != null) {
            response.setCustomerId(account.getCustomer().getId());
        }
        return response;
    }
}

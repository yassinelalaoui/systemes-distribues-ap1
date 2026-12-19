package ma.mohammedyassine.bankaccountservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.mohammedyassine.bankaccountservice.model.AccountType;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BankAccountRequest {
    private String id;
    private Double balance;
    private String currency;
    private AccountType type;
    private Long customerId;
}

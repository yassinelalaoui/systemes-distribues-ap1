package ma.mohammedyassine.bankaccountservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.mohammedyassine.bankaccountservice.model.AccountType;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BankAccountResponse {
    private String id;
    private Date createdAt;
    private double balance;
    private String currency;
    private AccountType type;
    private Long customerId;
}

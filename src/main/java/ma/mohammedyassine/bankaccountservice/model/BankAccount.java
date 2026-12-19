package ma.mohammedyassine.bankaccountservice.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BankAccount {
    @Id
    private String id;

    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt;

    private double balance;
    private String currency;

    @Enumerated(EnumType.STRING)
    private AccountType type;

    @ManyToOne
    @JsonIgnore
    private Customer customer;
}

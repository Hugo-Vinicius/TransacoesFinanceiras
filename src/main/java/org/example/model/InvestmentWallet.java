package org.example.model;


import lombok.Getter;
import lombok.ToString;

import java.time.OffsetDateTime;
import java.util.UUID;
import java.util.stream.Stream;

import static org.example.model.BankService.INVESTMENT;

@ToString
@Getter
public class InvestmentWallet extends Wallet {
    private InvestmentWallet investment;
    private AccountWallet account;

    public InvestmentWallet(final InvestmentWallet investment,
                            AccountWallet account,
                            final long amount) {
        super(INVESTMENT);
        this.investment = investment;
        this.account = account;
        addMoney(account.reduceMoney(amount), getService(), "investimento");
    }

    public void updateAmount(final long percent){
        var amount = getFunds() * percent / 100;
        var history = new MoneyAudit(UUID.randomUUID(), getService(),"rendimentos", OffsetDateTime.now());
        var money = Stream.generate(() -> new Money(history)).limit(amount).toList();
        this.money.addAll(money);
    }

    @Override
    public long initialFunds() {
        return 0;
    }

    public Object getInvestment() {
    }
}


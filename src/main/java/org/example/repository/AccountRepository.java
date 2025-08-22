package org.example.repository;

import lombok.Getter;
import org.example.exception.AccountNotFound;
import org.example.exception.PixInUse;
import org.example.model.AccountWallet;
import org.example.model.Money;

import java.util.List;

import static org.example.repository.CommonsRepository.checkFundsForTransaction;

@Getter
public class AccountRepository {
    private List<AccountWallet> accounts;

    public AccountWallet create(final List<String> pix, final long initialFunds){
        if(!accounts.isEmpty()) {
            var pixInUse = accounts.stream().flatMap(a -> a.getPix().stream()).toList();
            for (String p : pix) {
                if (pixInUse.contains(p)) {
                    throw new PixInUse("O pix '" + p + "'já está em uso");
                }
            }
        }

        var newAccount = new AccountWallet(initialFunds, pix);
        accounts.add(newAccount);
        return newAccount;
    }

    public void deposit(final String pix, final long fundsAmount){
        var target = findByPix(pix);
        target.addMoney(fundsAmount, "Depósito");
    }

    public long withdraw(final String pix, final long amount){
        var source = findByPix(pix);
        checkFundsForTransaction(source, amount);
        source.reduceMoney(amount);
        return amount;
    }

    public void transferMoney(final String sourcePix,final String targetPix, final long amount){
        var source = findByPix(sourcePix);
        checkFundsForTransaction(source, amount);
        var target = findByPix(targetPix);
        var message =  "Pix enviado de '" + sourcePix + "' para '" + targetPix + "'";
        List<Money> reduced = source.reduceMoney(amount);
        target.addMoney(reduced, source.getService(), message);
    }

    public AccountWallet findByPix(final String pix){
        return accounts.stream()
                .filter(a -> a.getPix().contains(pix))
                .findFirst()
                .orElseThrow(() -> new AccountNotFound("A conta de chave '"+ pix +"' não existe"));
    }

    public List<AccountWallet> list(){
        return this.accounts;
    }
}

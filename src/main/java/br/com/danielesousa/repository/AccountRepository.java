package br.com.danielesousa.repository;

import br.com.danielesousa.exception.AccountNotFoundException;
import br.com.danielesousa.model.AccountWallet;
import java.util.List;

import static br.com.danielesousa.repository.CommonsRepository.checkFundsTransactions;


public class AccountRepository {
    private List<AccountWallet> accounts;

    public AccountWallet create(final List<String> pix, final long initialFunds) {
        var newAccount = new AccountWallet(initialFunds, pix);
        accounts.add(newAccount);
        return newAccount;
    }

    public void deposit(final String pix, final long fundsAmount) {
        var target = findByPix(pix);
        target.addMoney(fundsAmount, "depósito");
    }

    public long withdraw(final String pix, final long amount) {
        var source = findByPix(pix);
        checkFundsTransactions(source, amount);
        source.reduceMoney(amount);
        return amount;
    }

    public void transferMoney(final String sourcePix, final String targetPix, final long amount) {
        var source = findByPix(sourcePix);
        checkFundsTransactions(source, amount);
        var target = findByPix(targetPix);
        var message = "Pix enviado com sucesso!";
        target.addMoney(source.reduceMoney(amount), source.getService(), message);
    }

    public AccountWallet findByPix(final String pix) {
        return (AccountWallet) accounts.stream()
                .filter(a -> a.getPix().contains(pix))
                .findFirst()
                .orElseThrow(() -> new AccountNotFoundException("Chave PIX " + pix + " não existe!"));
    }

    public List<AccountWallet> list() {
        return this.accounts;
    }
}

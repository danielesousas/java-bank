package br.com.danielesousa.repository;

import br.com.danielesousa.exception.WalletNotFoundException;
import br.com.danielesousa.model.Investment;
import br.com.danielesousa.model.InvestmentWallet;
import br.com.danielesousa.model.Wallet;
import static br.com.danielesousa.repository.CommonsRepository.checkFundsTransactions;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Stream;

public class InvestmentRepository {
    private final List<Investment> investments = new ArrayList<>();
    private final List<InvestmentWallet> wallets = new ArrayList<>();

    public InvestmentWallet withdraw(final String pix, final long funds) {
        var wallet = findWalletByAccountPix(pix);
        checkFundsTransactions(wallet, funds);
        wallet.getAccount().addMoney(wallet.reduceMoney(funds), wallet.getService(), "saque de investimento.");
        if (wallet.getFunds() == 0) {
            wallets.remove(wallet);
        }
        return wallet;
    }

    public void updateAccount(final long percent) {
        wallets.forEach(w -> w.updateAmount(percent));
    }

    public List<InvestmentWallet> findWalletByAccountPix(final String pix) {
        return this.wallets.stream()
                .filter(w -> w.getAccount().getPix().contains(pix))
                .findFirst()
                .orElseThrow(
                        () -> new WalletNotFoundException("A conta não foi encontrada");
    }

    public Investment findById(final long id) {
        return investments.stream().filter(a -> a.id() == id)
                .findFirst()
                .orElseThrow(
                        () -> new WalletNotFoundException("A investimento não fo encontrado.");
    }
}

package br.com.danielesousa.repository;

import br.com.danielesousa.exception.NotFoundEnoughException;
import br.com.danielesousa.model.AccountWallet;
import br.com.danielesousa.model.Money;
import br.com.danielesousa.model.MoneyAudit;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Stream;

import static br.com.danielesousa.model.BankService.ACCOUNT;
import static lombok.AccessLevel.PRIVATE;

@NoArgsConstructor(access = PRIVATE)
public final class CommonsRepository {

    public static void checkFundsTransactions(final AccountWallet source, final long amount) {
       if (source.getFunds() < amount) {
           throw new NotFoundEnoughException("Saldo insuficiente!");
       }
   }

   public static List<Money> generateMoney(final UUID transactionId, final long funds, final String description) {

        var history = new MoneyAudit(transactionId, ACCOUNT, description, OffsetDateTime.now());
        return Stream.generate(() -> new Money(history)).limit(funds).toList();
    }
}

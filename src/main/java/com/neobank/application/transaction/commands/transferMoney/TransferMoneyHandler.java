package com.neobank.application.transaction.commands.transferMoney;

import com.neobank.domain.account.Account;
import com.neobank.domain.account.AccountRepository;
import com.neobank.domain.cashback.CashbackPolicy;
import com.neobank.domain.cashback.CashbackService;
import com.neobank.domain.cashback.FixedRateCashbackPolicy;
import com.neobank.domain.transaction.Transaction;
import com.neobank.domain.transaction.TransactionRepository;
import com.neobank.domain.transaction.TransactionType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class TransferMoneyHandler {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final CashbackService cashbackService;

    public TransferMoneyHandler( AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
        // Pour l'instant taux fixe 2% — configurable plus tard
        CashbackPolicy policy = new FixedRateCashbackPolicy(new BigDecimal("2"));
        this.cashbackService = new CashbackService(policy);

    }

    @Transactional
    public Transaction handle(TransferMoneyCommand command) {

        // 1. Récupérer les comptes
        Account from = accountRepository.findById(command.fromAccountId());
        Account to = accountRepository.findById(command.toAccountId());

        //2. Appliquer les règles métier
        from.withdraw(command.amount());
        to.deposit(command.amount());

        // 3. Créer la transaction
        Transaction transaction = Transaction.create(
                command.fromAccountId(),
                command.toAccountId(),
                command.amount(),
                TransactionType.TRANSFER
        );
        transaction.complete();

        //4. Calculer le cashback
        BigDecimal cashback = cashbackService.computeCashback(command.amount());
        System.out.println("Cashback calculé : " + cashback + " MAD");

        //5. Sauvegarder
        accountRepository.save(from);
        accountRepository.save(to);
        transactionRepository.save(transaction);

        return transaction;
    }
}

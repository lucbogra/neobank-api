package com.neobank.application.account.commands.createAccount;

import com.neobank.domain.account.Account;
import com.neobank.domain.account.AccountRepository;
import com.neobank.domain.identity.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class CreateAccountHandler {

    private final AccountRepository accountRepository;
    private final UserRepository userRepository;

    public CreateAccountHandler(AccountRepository accountRepository, UserRepository userRepository) {
        this.accountRepository = accountRepository;
        this.userRepository = userRepository;
    }

    public Account handle(CreateAccountCommand command) {

        // Vérifier que l'utilisateur existe
        userRepository.getById(command.userId()); // ← lève UserNotFoundException si absent

        //créer le compte
        Account account = Account.create(
                command.userId(),
                command.currency()
        );
        accountRepository.save(account);
        return  account;
    }
}

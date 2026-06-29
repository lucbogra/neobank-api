package com.neobank.infrastructure.web.account;

import com.neobank.application.account.commands.createAccount.CreateAccountCommand;
import com.neobank.application.account.commands.createAccount.CreateAccountHandler;
import com.neobank.infrastructure.web.account.dto.AccountResponse;
import com.neobank.domain.account.Account;
import com.neobank.infrastructure.web.account.dto.CreateAccountRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final CreateAccountHandler createAccountHandler;

    public AccountController(CreateAccountHandler createAccountHandler) {
        this.createAccountHandler = createAccountHandler;
    }

    @PostMapping
    public ResponseEntity<AccountResponse> createAccount(@RequestBody CreateAccountRequest request) {
        Account account = createAccountHandler.handle(
                new CreateAccountCommand(
                        request.userId(),
                        request.currency()
                )
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(toResponse(account));
    }

    public AccountResponse toResponse(Account account) {
        return new AccountResponse(
                account.getId(),
                account.getUserId(),
                account.getBalance(),
                account.getCurrency(),
                account.getStatus().name()
        );
    }
}

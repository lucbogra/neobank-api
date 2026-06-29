package com.neobank.infrastructure.web.transaction;

import com.neobank.application.transaction.commands.transferMoney.TransferMoneyCommand;
import com.neobank.application.transaction.commands.transferMoney.TransferMoneyHandler;
import com.neobank.infrastructure.web.transaction.dto.TransactionResponse;
import com.neobank.domain.transaction.Transaction;
import com.neobank.infrastructure.web.transaction.dto.TransferMoneyRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransferMoneyHandler transferMoneyHandler;

    public TransactionController(TransferMoneyHandler transferMoneyHandler) {
        this.transferMoneyHandler = transferMoneyHandler;
    }

    @PostMapping("/transfer")
    public ResponseEntity<TransactionResponse> transfer(@RequestBody TransferMoneyRequest request) {
        Transaction transaction = transferMoneyHandler.handle(
                new TransferMoneyCommand(
                        request.fromAccountId(),
                        request.toAccountId(),
                        request.amount()
                )
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(toResponse(transaction));
    }

    public TransactionResponse toResponse(Transaction transaction) {
        return new TransactionResponse(
                transaction.getId(),
                transaction.getFromAccountId(),
                transaction.getToAccountId(),
                transaction.getAmount(),
                transaction.getType().name(),
                transaction.getStatus().name(),
                transaction.getCreatedAt()
        );
    }
}

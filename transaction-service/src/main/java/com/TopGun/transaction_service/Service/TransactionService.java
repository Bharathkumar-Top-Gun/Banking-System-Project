package com.TopGun.transaction_service.Service;

import com.TopGun.transaction_service.Entity.Transaction;
import com.TopGun.transaction_service.Repository.TransactionRepository;
import com.TopGun.transaction_service.Service.AccountClient;
import com.TopGun.transaction_service.Service.AccountDto;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


// TransactionService.java
@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final AccountServiceClient accountServiceClient;

    public TransactionService(TransactionRepository transactionRepository,
                              KafkaTemplate<String, String> kafkaTemplate,
                              AccountServiceClient accountServiceClient) {
        this.transactionRepository = transactionRepository;
        this.kafkaTemplate = kafkaTemplate;
        this.accountServiceClient = accountServiceClient;
    }

    private static final String TRANSACTION_TOPIC = "transaction-events";

    @CircuitBreaker(name = "transactionServiceCB", fallbackMethod = "transactionFallback")
    public Transaction createTransaction(Transaction transaction) {

        // Handle DEPOSIT
        if ("DEPOSIT".equalsIgnoreCase(transaction.getType())) {
            accountServiceClient.updateBalance(transaction.getToAccountId(), transaction.getAmount());
        }

        // Handle WITHDRAW
        else if ("WITHDRAW".equalsIgnoreCase(transaction.getType())) {
            accountServiceClient.updateBalance(transaction.getFromAccountId(), -transaction.getAmount());
        }

        // Handle TRANSFER
        else if ("TRANSFER".equalsIgnoreCase(transaction.getType())) {
            accountServiceClient.updateBalance(transaction.getFromAccountId(), -transaction.getAmount());
            accountServiceClient.updateBalance(transaction.getToAccountId(), transaction.getAmount());
        }

        // Save transaction
        Transaction saved = transactionRepository.save(transaction);

        // Publish Kafka event
        kafkaTemplate.send(TRANSACTION_TOPIC, "Transaction Completed: " + saved.getId());

        return saved;
    }

    public List<Transaction> getTransactionsByAccount(Long accountId) {
        return transactionRepository.findByFromAccountIdOrToAccountId(accountId, accountId);
    }

    public Transaction transactionFallback(Transaction transaction, Throwable t) {
        System.out.println("Fallback triggered: " + t.getMessage());
        return null;
    }
}

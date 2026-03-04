package com.foody.service;

import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import java.util.*;

@Service
public class JsonService {

    private static final String[] TRANSACTION_TYPES = {"CREDIT", "DEBIT", "UPI", "NEFT", "RTGS", "IMPS"};
    private static final String[] STATUSES = {"SUCCESS", "PENDING", "FAILED"};
    private static final String[] BANKS = {"SBI", "HDFC", "ICICI", "AXIS", "BOB"};
    private static final String[] CITIES = {"Chennai", "Bangalore", "Mumbai", "Delhi", "Hyderabad"};

    public Flux<Object> generateTransactions(int page, int size) {
        int start = (page - 1) * size + 1;
        return Flux.range(start, size)
                .map(this::buildTransaction);
    }

    private Map<String, Object> buildTransaction(int i) {
        Random random = new Random();

        // Nested - Account Details
        Map<String, Object> accountDetails = new LinkedHashMap<>();
        accountDetails.put("accountNumber", "ACC" + (100000 + i));
        accountDetails.put("accountType", i % 2 == 0 ? "SAVINGS" : "CURRENT");
        accountDetails.put("ifscCode", "HDFC000" + (i % 999));
        accountDetails.put("bankName", BANKS[i % BANKS.length]);
        accountDetails.put("branchCity", CITIES[i % CITIES.length]);

        // Nested - Beneficiary Details
        Map<String, Object> beneficiary = new LinkedHashMap<>();
        beneficiary.put("beneficiaryName", "Customer_" + i);
        beneficiary.put("beneficiaryAccount", "BEN" + (200000 + i));
        beneficiary.put("beneficiaryBank", BANKS[(i + 1) % BANKS.length]);
        beneficiary.put("beneficiaryIfsc", "ICICI000" + (i % 999));
        beneficiary.put("beneficiaryCity", CITIES[(i + 1) % CITIES.length]);

        // Main Transaction
        Map<String, Object> transaction = new LinkedHashMap<>();
        transaction.put("transactionId", "TXN" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        transaction.put("transactionType", TRANSACTION_TYPES[i % TRANSACTION_TYPES.length]);
        transaction.put("amount", 1000 + (i % 99000));
        transaction.put("currency", "INR");
        transaction.put("status", STATUSES[i % STATUSES.length]);
        transaction.put("transactionDate", "2025-0" + (1 + i % 9) + "-" + (10 + i % 18));
        transaction.put("referenceNumber", "REF" + (i * 7));
        transaction.put("description", "Payment from Customer_" + i);
        transaction.put("remarks", "Transaction " + i + " processed successfully");
        transaction.put("channel", i % 2 == 0 ? "MOBILE" : "NET_BANKING");
        transaction.put("accountDetails", accountDetails);
        transaction.put("beneficiaryDetails", beneficiary);

        return transaction;
    }
}
package com.nomnomcu.singleton;

import com.nomnomcu.model.Confectionery;
import java.util.ArrayList;
import java.util.List;

public class TransactionRepository {
    private static TransactionRepository instance;
    private List<Confectionery> transactions;

    private TransactionRepository() {
        transactions = new ArrayList<>();
    }

    public static TransactionRepository getInstance() {
        if (instance == null) {
            instance = new TransactionRepository();
        }
        return instance;
    }

    public void addTransaction(Confectionery confectionery) {
        this.transactions.add(confectionery);
    }

    public List<Confectionery> getTransactions() {
        return this.transactions;
    }
}
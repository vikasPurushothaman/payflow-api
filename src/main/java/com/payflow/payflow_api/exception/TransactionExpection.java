package com.payflow.payflow_api.exception;

public class TransactionExpection extends RuntimeException {

    public TransactionExpection() {
      super();
    }

    public TransactionExpection(String message) {
        super(message);
    }
}

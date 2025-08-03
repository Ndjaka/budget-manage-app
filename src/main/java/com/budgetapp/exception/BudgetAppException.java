package com.budgetapp.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class BudgetAppException extends RuntimeException {
    public BudgetAppException(String message) {
        super(message);
    }
}

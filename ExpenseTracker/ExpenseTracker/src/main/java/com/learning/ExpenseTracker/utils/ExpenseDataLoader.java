package com.learning.ExpenseTracker.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.learning.ExpenseTracker.model.Expense;
import jakarta.annotation.PostConstruct;
import lombok.Getter;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Component
public class ExpenseDataLoader {
    @Getter
    private static List<Expense> expenseList = new ArrayList<>();

    @PostConstruct
    public void init(){
        ObjectMapper objectMapper = new ObjectMapper();
        InputStream inputStream = getClass().getResourceAsStream("/expenses.json");
        try {
            expenseList = objectMapper.readValue(inputStream, new TypeReference<List<Expense>>() {
            });
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}

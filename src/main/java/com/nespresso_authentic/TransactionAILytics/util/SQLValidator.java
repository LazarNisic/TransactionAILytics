package com.nespresso_authentic.TransactionAILytics.util;

import org.springframework.stereotype.Component;

import java.util.regex.Pattern;

@Component
public class SQLValidator {

    private static final Pattern SAFE_SQL_PATTERN = Pattern.compile(
            "^(?i)\\s*SELECT\\s+.+\\s+FROM\\s+TRANSACTION_LOG.*",
            Pattern.DOTALL
    );

    public void validate(String sql) {
        if (!SAFE_SQL_PATTERN.matcher(sql).matches()) {
            throw new IllegalArgumentException("Invalid or potentially unsafe SQL query.");
        }

        if (sql.toLowerCase().contains(";") || sql.toLowerCase().contains("drop") || sql.toLowerCase().contains("delete")) {
            throw new IllegalArgumentException("SQL query contains forbidden keywords.");
        }
    }
}


package com.nespresso_authentic.TransactionAILytics.service;

import com.nespresso_authentic.TransactionAILytics.dto.QueryResult;
import com.nespresso_authentic.TransactionAILytics.util.AIClientImpl;
import com.nespresso_authentic.TransactionAILytics.util.ResultFormatter;
import com.nespresso_authentic.TransactionAILytics.util.SQLValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class QueryService {
    private final AIClientImpl aiClient;
    private final JdbcTemplate jdbcTemplate;
    private final ResultFormatter resultFormatter;
    private final SQLValidator sqlValidator;


    @Transactional
    public QueryResult processQuery(String naturalLanguageQuery) {
        String sql = aiClient.translateToSQL(naturalLanguageQuery);

        String trimmedSql = sql
                .replace("```sql", "")
                .replace("```", "")
                .trim()
                .replaceAll("\\s+", " ")
                .replaceAll(";\\s*$", "");


        sqlValidator.validate(trimmedSql);
        return executeQuery(trimmedSql);
    }

    @Transactional
    public QueryResult getAmountSumPerDay() {
        String query = "SELECT TRL_BUSINESS_DATE, SUM(TRL_AMT_TXN) AS total_transaction_amount" +
                " FROM TRANSACTION_LOG GROUP BY TRL_BUSINESS_DATE ORDER BY TRL_BUSINESS_DATE";
        return executeQuery(query);
    }

    @Transactional
    public QueryResult getTransactionCountPerDay() {
        String query = "SELECT TRL_BUSINESS_DATE, COUNT(*) AS transaction_count " +
                "FROM TRANSACTION_LOG GROUP BY TRL_BUSINESS_DATE ORDER BY TRL_BUSINESS_DATE";
        return executeQuery(query);
    }

    @Transactional
    public QueryResult getTopMCCs() {
        String query = "SELECT TRL_MCC_ID, COUNT(*) AS txn_count, SUM(TRL_AMT_TXN) AS total_transaction_amount " +
                "FROM TRANSACTION_LOG GROUP BY TRL_MCC_ID ORDER BY txn_count DESC LIMIT 10";
        return executeQuery(query);
    }

    @Transactional
    public QueryResult getTransactionCountPerTerminal() {
        String query = "SELECT TRL_CARD_ACPT_TERMINAL_IDENT, COUNT(*) AS transaction_count " +
                "FROM TRANSACTION_LOG GROUP BY TRL_CARD_ACPT_TERMINAL_IDENT";
        return executeQuery(query);
    }

    @Transactional
    public QueryResult getTransactionCountPerMonthPerType() {
        String query = "SELECT TO_CHAR(TRL_BUSINESS_DATE, 'MON') AS month, TRL_TSC_CODE, COUNT(*) AS transaction_count " +
                "FROM TRANSACTION_LOG GROUP BY TO_CHAR(TRL_BUSINESS_DATE, 'MON'), TRL_TSC_CODE ORDER BY MIN(TRL_BUSINESS_DATE), TRL_TSC_CODE";
        return executeQuery(query);
    }

    private QueryResult executeQuery(String query) {
        List<Map<String, Object>> rawData = jdbcTemplate.queryForList(query);
        return resultFormatter.format(query, rawData);
    }
}


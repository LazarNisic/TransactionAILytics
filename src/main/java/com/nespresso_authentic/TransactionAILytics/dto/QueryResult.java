package com.nespresso_authentic.TransactionAILytics.dto;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class QueryResult {
    private String sql;
    private List<Map<String, Object>> data;
    private String chartType; // optional: "bar", "pie", etc.

}

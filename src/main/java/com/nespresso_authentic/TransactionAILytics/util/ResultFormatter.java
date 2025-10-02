package com.nespresso_authentic.TransactionAILytics.util;

import com.nespresso_authentic.TransactionAILytics.dto.QueryResult;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class ResultFormatter {

    public QueryResult format(String sql, List<Map<String, Object>> rawData) {
        QueryResult result = new QueryResult();
        result.setSql(sql);
        result.setData(rawData);
        result.setChartType(suggestChartType(rawData));
        return result;
    }

    private String suggestChartType(List<Map<String, Object>> data) {
        if (data.size() > 1 && data.get(0).size() == 2) {
            return "bar";
        }
        return "table";
    }
}


package com.nespresso_authentic.TransactionAILytics.util;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class AIClient {

    //@Value("${ai.api.key}")
    private String apiKey;

    public String translateToSQL(String naturalLanguageQuery) {

        return callAIModel(naturalLanguageQuery);
    }

    private String callAIModel(String prompt) {
        return "...";
    }
}


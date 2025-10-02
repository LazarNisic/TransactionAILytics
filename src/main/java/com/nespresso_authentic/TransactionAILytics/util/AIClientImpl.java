package com.nespresso_authentic.TransactionAILytics.util;

import com.azure.ai.openai.models.ChatCompletionsOptions;
import com.azure.ai.openai.models.ChatRequestSystemMessage;
import com.azure.ai.openai.models.ChatRequestUserMessage;


import com.azure.ai.openai.OpenAIClient;
import com.azure.ai.openai.OpenAIClientBuilder;
import com.azure.core.credential.AzureKeyCredential;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@Slf4j
public class AIClientImpl {

    private final OpenAIClient client;

    public AIClientImpl(
            @Value("${azure.openai.api.key}") String apiKey,
            @Value("${azure.openai.endpoint}") String endpoint
    ) {
        this.client = new OpenAIClientBuilder()
                .endpoint(endpoint)
                .credential(new AzureKeyCredential(apiKey))
                .buildClient();
    }

    public String translateToSQL(String naturalLanguageQuery) {
        String prompt = buildPrompt(naturalLanguageQuery);

        ChatCompletionsOptions options = new ChatCompletionsOptions(
                Arrays.asList(
                        new ChatRequestSystemMessage("You are an expert SQL assistant."),
                        new ChatRequestUserMessage(prompt)
                )
        );

        return client.getChatCompletions("gpt-4.1", options)
                .getChoices()
                .get(0)
                .getMessage()
                .getContent();
    }


    private String buildPrompt(String userQuery) {
        return """
                Translate the following natural language question into a valid PostgreSQL SQL query.
                Use the table TRANSACTION_LOG with the following relevant columns:
                - TRL_BUSINESS_DATE (DATE)
                - TRL_PAN (VARCHAR)
                - TRL_AMT_TXN (NUMERIC)
                - TRL_TSC_CODE (NUMERIC)
                - TRL_CARD_TYPE (VARCHAR)
                - TRL_TXN_CUR_ISO_ID (NUMERIC)
                - TRL_APPROVAL_CODE (VARCHAR)
                - TRL_MESSAGE_TYPE (VARCHAR)
                - TRL_ACQR_INST_ID (VARCHAR)
                - TRL_MCC_ID (NUMERIC)
                - trl_message_reason_code (NUMERIC)
                - trl_date_expiry (VARCHAR), in format YYMM
                - trl_authorised_by (VARCHAR)
                - trl_approval_code (VARCHAR)

                Use ISO standard date filtering (e.g., '2025-06-01' AND '2025-06-30').

                Natural language query: "%s"

                Return only the SQL query, without explanation.
                """.formatted(userQuery);
    }
}

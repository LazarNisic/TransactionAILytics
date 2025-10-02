package com.nespresso_authentic.TransactionAILytics.controller;

import com.nespresso_authentic.TransactionAILytics.dto.QueryRequest;
import com.nespresso_authentic.TransactionAILytics.dto.QueryResult;
import com.nespresso_authentic.TransactionAILytics.service.QueryService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/query")
@RequiredArgsConstructor
@Validated
@Tag(name = "01 Query", description = "List of Query methods")
public class QueryController {

    private final QueryService queryService;

    @PostMapping
    public ResponseEntity<QueryResult> handleNaturalLanguageQuery(@RequestBody QueryRequest request) {
        QueryResult result = queryService.processQuery(request.getNaturalLanguageQuery());
        return ResponseEntity.ok(result);
    }

    @PostMapping(value = "/get-amount-sum-per-day")
    public ResponseEntity<QueryResult> getAmountSumPerDay() {
        QueryResult result = queryService.getAmountSumPerDay();
        return ResponseEntity.ok(result);
    }

    @PostMapping(value = "/get-transaction-count-per-day")
    public ResponseEntity<QueryResult> getTransactionCountPerDay() {
        QueryResult result = queryService.getTransactionCountPerDay();
        return ResponseEntity.ok(result);
    }

    @PostMapping(value = "/get-top-mccs")
    public ResponseEntity<QueryResult> getTopMCCs() {
        QueryResult result = queryService.getTopMCCs();
        return ResponseEntity.ok(result);
    }

    @PostMapping(value = "/get-transaction-count-per-terminal")
    public ResponseEntity<QueryResult> getTransactionCountPerTerminal() {
        QueryResult result = queryService.getTransactionCountPerTerminal();
        return ResponseEntity.ok(result);
    }

    @PostMapping(value = "/get-transaction-count-per-month-per-type")
    public ResponseEntity<QueryResult> getTransactionCountPerMonthPerType() {
        QueryResult result = queryService.getTransactionCountPerMonthPerType();
        return ResponseEntity.ok(result);
    }

}


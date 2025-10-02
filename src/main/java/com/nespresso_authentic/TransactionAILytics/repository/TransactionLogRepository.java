package com.nespresso_authentic.TransactionAILytics.repository;

import com.nespresso_authentic.TransactionAILytics.model.TransactionLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionLogRepository extends JpaRepository<TransactionLog, Long> {
}

package com.tenet.ob.core.automation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tenet.ob.core.automation.entities.AutomationLog;

@Repository
public interface AutomationRuleAuditLogRepository extends JpaRepository<AutomationLog, Long>{

}

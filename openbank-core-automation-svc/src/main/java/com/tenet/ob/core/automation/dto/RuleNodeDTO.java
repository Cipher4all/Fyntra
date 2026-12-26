package com.tenet.ob.core.automation.dto;

import java.util.List;

import com.tenet.ob.core.automation.enums.ConditionOperator;
import com.tenet.ob.core.automation.enums.LogicalOperator;
import com.tenet.ob.core.automation.enums.NodeType;

import lombok.Data;

@Data
public class RuleNodeDTO {

    NodeType type;

    LogicalOperator operator;

    String field;
    ConditionOperator conditionOperator;
    Object value;

    List<RuleNodeDTO> children;
	
	
}

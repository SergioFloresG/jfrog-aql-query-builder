package com.mrgenis.jfrogaql.criterion;

import com.mrgenis.jfrogaql.AqlVisitor;
import com.mrgenis.jfrogaql.enums.AqlOperator;

import java.util.Arrays;
import java.util.List;

public class LogicalCriterion implements Criterion {
    private final AqlOperator operator;
    private final List<Criterion> criteria;

    public LogicalCriterion(AqlOperator operator, Criterion... criteria) {
        if (!operator.isLogical()) {
            throw new IllegalArgumentException("Operator must be logical ($and, $or, $msp)");
        }
        this.operator = operator;
        this.criteria = Arrays.asList(criteria);
    }

    public AqlOperator getOperator() {
        return operator;
    }

    public List<Criterion> getCriteria() {
        return criteria;
    }

    @Override
    public void accept(AqlVisitor visitor) {
        visitor.visit(this);
    }
}

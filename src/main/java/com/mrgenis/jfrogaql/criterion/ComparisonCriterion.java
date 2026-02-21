package com.mrgenis.jfrogaql.criterion;

import com.mrgenis.jfrogaql.AqlVisitor;
import com.mrgenis.jfrogaql.enums.AqlOperator;

public class ComparisonCriterion implements Criterion {
    private final String field;
    private final AqlOperator operator;
    private final Object value;

    public ComparisonCriterion(String field, AqlOperator operator, Object value) {
        if (!operator.isComparison()) {
            throw new IllegalArgumentException("Operator must be a comparison operator");
        }
        this.field = field;
        this.operator = operator;
        this.value = value;
    }

    public String getField() {
        return field;
    }

    public AqlOperator getOperator() {
        return operator;
    }

    public Object getValue() {
        return value;
    }

    @Override
    public void accept(AqlVisitor visitor) {
        visitor.visit(this);
    }
}

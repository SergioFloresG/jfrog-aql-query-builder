package com.mrgenis.jfrogaql.enums;

public enum AqlOperator {
    EQ("$eq"),
    NE("$ne"),
    GT("$gt"),
    GTE("$gte"),
    LT("$lt"),
    LTE("$lte"),
    MATCH("$match"),
    NMATCH("$nmatch"),
    BEFORE("$before"),
    LAST("$last"),
    AND("$and", true),
    OR("$or", true),
    MSP("$msp", true);

    private final String value;
    private final boolean logical;

    AqlOperator(String value) {
        this(value, false);
    }

    AqlOperator(String value, boolean logical) {
        this.value = value;
        this.logical = logical;
    }

    public String getValue() {
        return value;
    }

    public boolean isLogical() {
        return logical;
    }

    public boolean isComparison() {
        return !logical;
    }
}

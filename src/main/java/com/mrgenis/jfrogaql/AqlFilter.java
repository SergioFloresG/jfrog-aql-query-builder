package com.mrgenis.jfrogaql;

import com.mrgenis.jfrogaql.criterion.ComparisonCriterion;
import com.mrgenis.jfrogaql.criterion.Criterion;
import com.mrgenis.jfrogaql.criterion.LogicalCriterion;
import com.mrgenis.jfrogaql.enums.AqlOperator;

public class AqlFilter {

    private AqlFilter() {}

    public static Criterion eq(String field, Object value) {
        return new ComparisonCriterion(field, AqlOperator.EQ, value);
    }

    public static Criterion ne(String field, Object value) {
        return new ComparisonCriterion(field, AqlOperator.NE, value);
    }

    public static Criterion gt(String field, Object value) {
        return new ComparisonCriterion(field, AqlOperator.GT, value);
    }

    public static Criterion gte(String field, Object value) {
        return new ComparisonCriterion(field, AqlOperator.GTE, value);
    }

    public static Criterion lt(String field, Object value) {
        return new ComparisonCriterion(field, AqlOperator.LT, value);
    }

    public static Criterion lte(String field, Object value) {
        return new ComparisonCriterion(field, AqlOperator.LTE, value);
    }

    public static Criterion match(String field, String pattern) {
        return new ComparisonCriterion(field, AqlOperator.MATCH, pattern);
    }

    public static Criterion nmatch(String field, String pattern) {
        return new ComparisonCriterion(field, AqlOperator.NMATCH, pattern);
    }

    public static Criterion before(String field, String time) {
        return new ComparisonCriterion(field, AqlOperator.BEFORE, time);
    }

    public static Criterion last(String field, String time) {
        return new ComparisonCriterion(field, AqlOperator.LAST, time);
    }

    public static Criterion and(Criterion... criteria) {
        return new LogicalCriterion(AqlOperator.AND, criteria);
    }

    public static Criterion or(Criterion... criteria) {
        return new LogicalCriterion(AqlOperator.OR, criteria);
    }

    public static Criterion msp(Criterion... criteria) {
        return new LogicalCriterion(AqlOperator.MSP, criteria);
    }
}

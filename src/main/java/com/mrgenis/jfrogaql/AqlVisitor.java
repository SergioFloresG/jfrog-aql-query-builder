package com.mrgenis.jfrogaql;

import com.mrgenis.jfrogaql.criterion.ComparisonCriterion;
import com.mrgenis.jfrogaql.criterion.LogicalCriterion;

public interface AqlVisitor {
    void visit(ComparisonCriterion criterion);
    void visit(LogicalCriterion criterion);
}

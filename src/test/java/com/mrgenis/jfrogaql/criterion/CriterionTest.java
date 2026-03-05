package com.mrgenis.jfrogaql.criterion;

import com.mrgenis.jfrogaql.enums.AqlOperator;
import junit.framework.TestCase;

public class CriterionTest extends TestCase {

  public void testLogicalCriterionWithMatchShouldFail() {
    try {
      new LogicalCriterion(AqlOperator.MATCH,
          new ComparisonCriterion("field", AqlOperator.EQ, "value"));
      fail("Should have thrown IllegalArgumentException");
    } catch (IllegalArgumentException e) {
      assertEquals("Operator must be logical ($and, $or, $msp)", e.getMessage());
    }
  }

  public void testLogicalCriterionWithAndShouldSucceed() {
    Criterion c = new ComparisonCriterion("field", AqlOperator.EQ, "value");
    LogicalCriterion lc = new LogicalCriterion(AqlOperator.AND, c);
    assertEquals(AqlOperator.AND, lc.getOperator());
  }

  public void testComparisonCriterionWithAndShouldFail() {
    try {
      new ComparisonCriterion("field", AqlOperator.AND, "value");
      fail("Should have thrown IllegalArgumentException");
    } catch (IllegalArgumentException e) {
      assertEquals("Operator must be a comparison operator", e.getMessage());
    }
  }

  public void testComparisonCriterionWithEqShouldSucceed() {
    ComparisonCriterion cc = new ComparisonCriterion("field", AqlOperator.EQ, "value");
    assertEquals(AqlOperator.EQ, cc.getOperator());
  }

  public void testLogicalCriterionWithMspShouldSucceed() {
    Criterion c = new ComparisonCriterion("field", AqlOperator.EQ, "value");
    LogicalCriterion lc = new LogicalCriterion(AqlOperator.MSP, c);
    assertEquals(AqlOperator.MSP, lc.getOperator());
  }

  public void testComparisonCriterionWithMspShouldFail() {
    try {
      new ComparisonCriterion("field", AqlOperator.MSP, "value");
      fail("Should have thrown IllegalArgumentException");
    } catch (IllegalArgumentException e) {
      assertEquals("Operator must be a comparison operator", e.getMessage());
    }
  }
}

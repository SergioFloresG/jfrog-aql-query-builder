package com.mrgenis.jfrogaql;

import com.mrgenis.jfrogaql.criterion.ComparisonCriterion;
import com.mrgenis.jfrogaql.criterion.Criterion;
import com.mrgenis.jfrogaql.criterion.LogicalCriterion;
import java.util.List;

public class AqlGenerator implements AqlVisitor {

  private final StringBuilder builder = new StringBuilder();

  @Override
  public void visit(ComparisonCriterion criterion) {
    builder.append("\"").append(criterion.getField()).append("\":{");
    builder.append("\"").append(criterion.getOperator().getValue()).append("\":");
    appendValue(criterion.getValue());
    builder.append("}");
  }

  @Override
  public void visit(LogicalCriterion criterion) {
    builder.append("\"").append(criterion.getOperator().getValue()).append("\":[");
    List<Criterion> subCriteria = criterion.getCriteria();
    for (int i = 0; i < subCriteria.size(); i++) {
      builder.append("{");
      subCriteria.get(i).accept(this);
      builder.append("}");
      if (i < subCriteria.size() - 1) {
        builder.append(",");
      }
    }
    builder.append("]");
  }

  private void appendValue(Object value) {
    if (value == null) {
      builder.append("null");
    } else if (value instanceof String) {
      builder.append("\"").append(value).append("\"");
    } else {
      builder.append(value.toString());
    }
  }

  public String generate(AqlQuery query) {
    StringBuilder sb = new StringBuilder();
    sb.append(query.getDomain()).append(".find(");

    if (query.getCriteria() != null) {
      sb.append("{");
      builder.setLength(0); // Reset internal builder
      query.getCriteria().accept(this);
      sb.append(builder.toString());
      sb.append("}");
    } else {
      sb.append("{}");
    }
    sb.append(")");

    if (!query.getIncludeFields().isEmpty()) {
      sb.append(".include(");
      for (int i = 0; i < query.getIncludeFields().size(); i++) {
        sb.append("\"").append(query.getIncludeFields().get(i)).append("\"");
        if (i < query.getIncludeFields().size() - 1) {
          sb.append(",");
        }
      }
      sb.append(")");
    }

    if (query.getSortDirection() != null && !query.getSortFields().isEmpty()) {
      sb.append(".sort({");
      sb.append("\"").append(query.getSortDirection().getValue()).append("\":[");
      for (int i = 0; i < query.getSortFields().size(); i++) {
        sb.append("\"").append(query.getSortFields().get(i)).append("\"");
        if (i < query.getSortFields().size() - 1) {
          sb.append(",");
        }
      }
      sb.append("]})");
    }

    if (query.getOffset() != null) {
      sb.append(".offset(").append(query.getOffset()).append(")");
    }

    if (query.getLimit() != null) {
      sb.append(".limit(").append(query.getLimit()).append(")");
    }

    if (query.getDistinct() != null && query.getDistinct()) {
      // Some AQL documentation suggests .distinct(), but usually it is passed to find or handled differently.
      // Based on DT, it is a method .distinct(boolean)
      sb.append(".distinct(").append(query.getDistinct()).append(")");
    }

    return sb.toString();
  }
}

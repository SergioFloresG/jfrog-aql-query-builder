package com.mrgenis.jfrogaql;

import com.mrgenis.jfrogaql.criterion.Criterion;
import com.mrgenis.jfrogaql.enums.SortDirection;
import java.util.ArrayList;
import java.util.List;

public class AqlQuery {

  private String domain;
  private Criterion criteria;
  private List<String> includeFields = new ArrayList<>();
  private SortDirection sortDirection;
  private List<String> sortFields = new ArrayList<>();
  private Integer offset;
  private Integer limit;
  private Boolean distinct;

  public String getDomain() {
    return domain;
  }

  public void setDomain(String domain) {
    this.domain = domain;
  }

  public Criterion getCriteria() {
    return criteria;
  }

  public void setCriteria(Criterion criteria) {
    this.criteria = criteria;
  }

  public List<String> getIncludeFields() {
    return includeFields;
  }

  public void setIncludeFields(List<String> includeFields) {
    this.includeFields = includeFields;
  }

  public SortDirection getSortDirection() {
    return sortDirection;
  }

  public void setSortDirection(SortDirection sortDirection) {
    this.sortDirection = sortDirection;
  }

  public List<String> getSortFields() {
    return sortFields;
  }

  public void setSortFields(List<String> sortFields) {
    this.sortFields = sortFields;
  }

  public Integer getOffset() {
    return offset;
  }

  public void setOffset(Integer offset) {
    this.offset = offset;
  }

  public Integer getLimit() {
    return limit;
  }

  public void setLimit(Integer limit) {
    this.limit = limit;
  }

  public Boolean getDistinct() {
    return distinct;
  }

  public void setDistinct(Boolean distinct) {
    this.distinct = distinct;
  }
}

package com.mrgenis.jfrogaql;

import com.mrgenis.jfrogaql.criterion.Criterion;
import com.mrgenis.jfrogaql.enums.Domain;
import com.mrgenis.jfrogaql.enums.SortDirection;
import java.util.Arrays;

public class AqlBuilder {

    private final AqlQuery query;

    private AqlBuilder(String domain) {
        this.query = new AqlQuery();
        this.query.setDomain(domain);
    }

    public static AqlBuilder find(Domain domain) {
        return new AqlBuilder(domain.getValue());
    }

    public static AqlBuilder find(String domain) {
        return new AqlBuilder(domain);
    }

    public AqlBuilder where(Criterion criteria) {
        this.query.setCriteria(criteria);
        return this;
    }

    public AqlBuilder include(String... fields) {
        this.query.getIncludeFields().addAll(Arrays.asList(fields));
        return this;
    }

    public AqlBuilder sort(SortDirection direction, String... fields) {
        this.query.setSortDirection(direction);
        this.query.getSortFields().addAll(Arrays.asList(fields));
        return this;
    }

    public AqlBuilder offset(int offset) {
        this.query.setOffset(offset);
        return this;
    }

    public AqlBuilder limit(int limit) {
        this.query.setLimit(limit);
        return this;
    }

    public AqlBuilder distinct(boolean distinct) {
        this.query.setDistinct(distinct);
        return this;
    }

    public String build() {
        return new AqlGenerator().generate(query);
    }
}

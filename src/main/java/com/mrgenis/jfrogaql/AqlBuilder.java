package com.mrgenis.jfrogaql;

import com.mrgenis.jfrogaql.enums.Domain;

public class AqlBuilder {

    private String domain;

    private AqlBuilder(String domain) {
        this.domain = domain;
    }

    public static AqlBuilder find(Domain domain) {
        return new AqlBuilder(domain.getValue());
    }

    public static AqlBuilder find(String domain) {
        return new AqlBuilder(domain);
    }

    // Rest of Fluent API will be implemented in Phase 3
    public String build() {
        return domain + ".find({})"; // Simple placeholder for now
    }
}

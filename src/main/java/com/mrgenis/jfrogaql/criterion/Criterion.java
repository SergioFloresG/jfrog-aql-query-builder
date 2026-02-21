package com.mrgenis.jfrogaql.criterion;

import com.mrgenis.jfrogaql.AqlVisitor;

public interface Criterion {
    void accept(AqlVisitor visitor);
}

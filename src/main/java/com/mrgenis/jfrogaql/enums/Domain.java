package com.mrgenis.jfrogaql.enums;

public enum Domain {
    ITEMS("items"),
    BUILD("build"),
    ENTRIES("entries"),
    ARTIFACTS("artifacts");

    private final String value;

    Domain(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}

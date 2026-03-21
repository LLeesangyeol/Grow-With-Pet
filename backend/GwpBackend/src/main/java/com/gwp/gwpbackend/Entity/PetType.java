package com.gwp.gwpbackend.Entity;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum PetType {
    pig("pig", "돼지"),
    dog("dog", "강아지"),
    cat("cat", "고양이"),
    bird("bird", "앵무새", "닭");

    private final String dbValue;
    private final String[] legacyAliases;

    PetType(String dbValue, String... legacyAliases) {
        this.dbValue = dbValue;
        this.legacyAliases = legacyAliases;
    }

    @JsonValue
    public String getDbValue() {
        return dbValue;
    }

    @JsonCreator
    public static PetType fromValue(String value) {
        if (value == null) {
            return null;
        }

        for (PetType petType : values()) {
            if (petType.dbValue.equalsIgnoreCase(value) || petType.name().equalsIgnoreCase(value)) {
                return petType;
            }

            for (String alias : petType.legacyAliases) {
                if (alias.equals(value)) {
                    return petType;
                }
            }
        }

        throw new IllegalArgumentException("지원하지 않는 펫 타입입니다: " + value);
    }
}

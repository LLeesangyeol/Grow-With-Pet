package com.gwp.gwpbackend.Entity;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class PetTypeConverter implements AttributeConverter<PetType, String> {

    @Override
    public String convertToDatabaseColumn(PetType attribute) {
        return attribute == null ? null : attribute.getDbValue();
    }

    @Override
    public PetType convertToEntityAttribute(String dbData) {
        return dbData == null ? null : PetType.fromValue(dbData);
    }
}

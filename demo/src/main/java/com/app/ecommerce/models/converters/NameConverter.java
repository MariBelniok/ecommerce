package com.app.ecommerce.models.converters;

import com.app.ecommerce.models.valueObjects.Name;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class NameConverter implements AttributeConverter<Name, String> {
    @Override
    public String convertToDatabaseColumn(Name name) {
        return name.getName() != null ? name.getName() : null;
    }

    @Override
    public Name convertToEntityAttribute(String name) {
        return name != null ? new Name(name) : null;
    }
}

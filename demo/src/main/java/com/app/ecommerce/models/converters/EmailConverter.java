package com.app.ecommerce.models.converters;

import com.app.ecommerce.models.valueObjects.Email;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class EmailConverter implements AttributeConverter<Email, String> {
    @Override
    public String convertToDatabaseColumn(Email email) {
        return email.getEmail() != null ? email.get_email() : null;
    }

    @Override
    public Email convertToEntityAttribute(String email) {
        return email != null ? new Email(email) : null;
    }
}

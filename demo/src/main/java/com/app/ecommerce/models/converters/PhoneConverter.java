package com.app.ecommerce.models.converters;

import com.app.ecommerce.models.valueObjects.Phone;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class PhoneConverter implements AttributeConverter<Phone, String> {
    @Override
    public String convertToDatabaseColumn(Phone phone) {
        return phone.getPhone() != null ? phone.getPhone() : null;
    }

    @Override
    public Phone convertToEntityAttribute(String phone) {
        return phone != null ? new Phone(phone) : null;
    }
}

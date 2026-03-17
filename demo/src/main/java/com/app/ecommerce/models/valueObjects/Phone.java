package com.app.ecommerce.models.valueObjects;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Phone {
    private String _phone;

    public Phone(String phone) {
        if (!isValidPhone(phone)) {
            throw new IllegalArgumentException("Invalid phone number format");
        }
        _phone = phone;
    }

    private boolean isValidPhone(String phone) {
        String phoneRegex = "^\\+?[1-9]\\d{1,14}$"; // E.164 format
        return phone.matches(phoneRegex);
    }

    public String getPhone() {
        return _phone;
    }
}

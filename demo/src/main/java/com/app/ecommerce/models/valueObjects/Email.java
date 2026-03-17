package com.app.ecommerce.models.valueObjects;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Email {
    private String _email;

    public Email(String email) {
        if (email == null) {
            throw new IllegalArgumentException("Email cannot be empty");
        }

        if (!isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid email format");
        }
        _email = email;
    }

    private boolean isValidEmail(String email) {
        String emailRegex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        return email.matches(emailRegex);
    }

    public String getEmail() {
        return _email;
    }
}

package com.app.ecommerce.models.valueObjects;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Name {
    private String _name;

    public Name(String name) {
        if(!isValidName(name)) {
            throw new IllegalArgumentException("Invalid name format");
        }
        _name = name;
    }

    private boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty();
    }

    public String getName() {
        return _name;
    }
}

package com.app.ecommerce.models;

import com.app.ecommerce.enums.UserRole;
import com.app.ecommerce.models.converters.EmailConverter;
import com.app.ecommerce.models.converters.NameConverter;
import com.app.ecommerce.models.converters.PhoneConverter;
import com.app.ecommerce.models.valueObjects.Email;
import com.app.ecommerce.models.valueObjects.Name;
import com.app.ecommerce.models.valueObjects.Phone;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Convert(converter = NameConverter.class)
    private Name firstName;

    @Convert(converter = NameConverter.class)
    private Name lastName;

    @Convert(converter = EmailConverter.class)
    private Email email;

    @Convert(converter = PhoneConverter.class)
    private Phone phone;

    private UserRole role = UserRole.CUSTOMER;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "address_id", referencedColumnName = "id")
    private Address address;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}

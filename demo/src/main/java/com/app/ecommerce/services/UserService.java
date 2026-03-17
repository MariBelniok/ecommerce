package com.app.ecommerce.services;

import com.app.ecommerce.dtos.AddressDTO;
import com.app.ecommerce.dtos.UserRequestDTO;
import com.app.ecommerce.dtos.UserResponseDTO;
import com.app.ecommerce.models.Address;
import com.app.ecommerce.models.User;
import com.app.ecommerce.models.valueObjects.Email;
import com.app.ecommerce.models.valueObjects.Name;
import com.app.ecommerce.models.valueObjects.Phone;
import com.app.ecommerce.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll().stream().map(this::mapToDTO).toList();
    }

    public UserResponseDTO createUser(UserRequestDTO userRequest) {
        var user = new User();
        updateUserFromRequest(user, userRequest);
        userRepository.save(user);
        return mapToDTO(user);
    }

    private void updateUserFromRequest(User user, UserRequestDTO userRequest) {
        var firstName = new Name(userRequest.getFirstName());
        var lastName = new Name(userRequest.getLastName());
        var email = new Email(userRequest.getEmail());
        var phone = new Phone(userRequest.getPhone());
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setEmail(email);
        user.setPhone(phone);
        if (userRequest.getAddress() != null) {
            Address address = new Address();
            address.setStreet(userRequest.getAddress().getStreet());
            address.setNumber(userRequest.getAddress().getNumber());
            address.setCity(userRequest.getAddress().getCity());
            address.setState(userRequest.getAddress().getState());
            address.setZipCode(userRequest.getAddress().getZipCode());
            address.setCountry(userRequest.getAddress().getCountry());
            user.setAddress(address);
        }
    }

    public Optional<UserResponseDTO> getUser(Long id) {
        return userRepository.findById(id).map(this::mapToDTO);
    }

    public Optional<UserResponseDTO> updateUser(Long id, UserRequestDTO updatedUser) {
        return userRepository.findById(id)
                .map((user) -> {
                    updateUserFromRequest(user, updatedUser);
                    userRepository.save(user);
                    return mapToDTO(user);
                });
    }

    public Optional<UserResponseDTO> updatePartialUser(Long id, UserRequestDTO updatedUser) {
        return userRepository.findById(id)
                .map((user) -> {
                    updatePartialUserFromRequest(user, updatedUser);
                    userRepository.save(user);
                    return mapToDTO(user);
                });
    }

    private void updatePartialUserFromRequest(User user, UserRequestDTO updatedUser) {
        if (updatedUser.getFirstName() != null) {
            var firstName = new Name(updatedUser.getFirstName());
            user.setFirstName(firstName);
        }
        if (updatedUser.getLastName() != null) {
            var lastName = new Name(updatedUser.getLastName());
            user.setLastName(lastName);
        }
        if (updatedUser.getEmail() != null) {
            var email = new Email(updatedUser.getEmail());
            user.setEmail(email);
        }
        if (updatedUser.getPhone() != null) {
            var phone = new Phone(updatedUser.getPhone());
            user.setPhone(phone);
        }
        if (updatedUser.getAddress() != null) {
            Address address = user.getAddress() != null ? user.getAddress() : new Address();
            if (updatedUser.getAddress().getStreet() != null) {
                address.setStreet(updatedUser.getAddress().getStreet());
            }
            if (updatedUser.getAddress().getNumber() != null) {
                address.setNumber(updatedUser.getAddress().getNumber());
            }
            if (updatedUser.getAddress().getCity() != null) {
                address.setCity(updatedUser.getAddress().getCity());
            }
            if (updatedUser.getAddress().getState() != null) {
                address.setState(updatedUser.getAddress().getState());
            }
            if (updatedUser.getAddress().getZipCode() != null) {
                address.setZipCode(updatedUser.getAddress().getZipCode());
            }
            if (updatedUser.getAddress().getCountry() != null) {
                address.setCountry(updatedUser.getAddress().getCountry());
            }
            user.setAddress(address);
        }
    }

    private UserResponseDTO mapToDTO(User user) {
        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setFirstName(user.getFirstName().getName());
        dto.setLastName(user.getLastName().getName());
        dto.setEmail(user.getEmail().getEmail());
        dto.setPhone(user.getPhone().getPhone());
        dto.setRole(user.getRole());
        dto.setAddress(user.getAddress() != null ? mapAddressToDTO(user.getAddress()) : null);
        return dto;
    }

    private AddressDTO mapAddressToDTO(Address address) {
        AddressDTO dto = new AddressDTO();
        dto.setId(address.getId());
        dto.setStreet(address.getStreet());
        dto.setNumber(address.getNumber());
        dto.setCity(address.getCity());
        dto.setState(address.getState());
        dto.setZipCode(address.getZipCode());
        dto.setCountry(address.getCountry());
        return dto;
    }
}

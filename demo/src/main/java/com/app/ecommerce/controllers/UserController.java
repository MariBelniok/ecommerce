package com.app.ecommerce.controllers;

import com.app.ecommerce.dtos.UserRequestDTO;
import com.app.ecommerce.dtos.UserResponseDTO;
import com.app.ecommerce.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
        return new ResponseEntity<>(userService.getAllUsers(), HttpStatus.OK);
    }

    @GetMapping("{id}")
    public ResponseEntity<UserResponseDTO> getUser(@PathVariable Long id) {
        return userService.getUser(id)
                .map((user) -> new ResponseEntity<>(user, HttpStatus.OK))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<UserResponseDTO> createUser(@RequestBody UserRequestDTO user) {
        return new ResponseEntity<>(userService.createUser(user), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDTO> updateUser(
            @PathVariable Long id,
            @RequestBody UserRequestDTO updatedUser) {
        return userService.updateUser(id, updatedUser)
                .map((user) -> new ResponseEntity<>(user, HttpStatus.OK))
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<UserResponseDTO> updatePartialUser(
            @PathVariable Long id,
            @RequestBody UserRequestDTO updatedUser) {
        return userService.updatePartialUser(id, updatedUser)
                .map((user) -> new ResponseEntity<>(user, HttpStatus.OK))
                .orElse(ResponseEntity.notFound().build());
    }
}

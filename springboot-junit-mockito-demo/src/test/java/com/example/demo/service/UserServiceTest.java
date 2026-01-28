package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.exception.UserNotFoundException;
import com.example.demo.repository.UserRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    // ================= SAVE USER =================
    @Test
    void testSaveUser() {
        User user = new User(null, "Ashish", "ashish@gmail.com");

        when(userRepository.save(user))
                .thenReturn(new User(1L, "Ashish", "ashish@gmail.com"));

        User savedUser = userService.saveUser(user);

        assertNotNull(savedUser.getId());
        assertEquals("Ashish", savedUser.getName());
        assertEquals("ashish@gmail.com", savedUser.getEmail());
    }

    // ================= GET USER BY ID (SUCCESS) =================
    @Test
    void testGetUserById_Success() {
        User user = new User(1L, "Ashish", "ashish@gmail.com");

        when(userRepository.findById(1L))
                .thenReturn(Optional.of(user));

        User result = userService.getUserById(1L);

        assertEquals("Ashish", result.getName());
        assertEquals("ashish@gmail.com", result.getEmail());
    }

    // ================= GET USER BY ID (NOT FOUND) =================
    @Test
    void testGetUserById_NotFound() {
        when(userRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                UserNotFoundException.class,
                () -> userService.getUserById(1L)
        );
    }

    // ================= GET ALL USERS =================
    @Test
    void testGetAllUsers() {
        when(userRepository.findAll())
                .thenReturn(List.of(
                        new User(1L, "A", "a@gmail.com"),
                        new User(2L, "B", "b@gmail.com")
                ));

        List<User> users = userService.getAllUsers();

        assertEquals(2, users.size());
    }
}

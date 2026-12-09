package com.demo.success.junit;

import com.demo.repository.DataStore;
import com.demo.service.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;
import static org.junit.jupiter.api.Assertions.*;

class AuthServiceTest {
    private final AuthService auth = new AuthService();

    @BeforeEach
    void reset() { DataStore.getInstance().reset(); }

    @Test
    void ju01_activeLogin() {
        assertEquals("admin", auth.login("admin", "Admin@123").getUsername());
    }

    @Test
    void ju02_lockedLogin() {
        assertThrows(IllegalStateException.class, () -> auth.login("lockeduser", "Lock@123"));
    }

    @ParameterizedTest
    @CsvSource({"admin,admin@123", "missing,Admin@123", ",Admin@123", "admin,"})
    void ju03_invalidLogin(String username, String password) {
        assertThrows(IllegalArgumentException.class, () -> auth.login(username, password));
    }

    @ParameterizedTest
    @ValueSource(ints = {4, 20})
    void ju04_registerAtUsernameLimits(int length) {
        var user = auth.register("u".repeat(length), "new@example.com", "Pass01", "Pass01");
        assertTrue(user.isActive());
        assertEquals("USER", user.getRole());
        assertSame(user, auth.login(user.getUsername(), "Pass01"));
    }

    @ParameterizedTest
    @CsvSource({"abc,new@example.com,Pass01,Pass01", "abcdefghijklmnopqrstu,new@example.com,Pass01,Pass01",
        "bad!,new@example.com,Pass01,Pass01", "ADMIN,new@example.com,Pass01,Pass01",
        "new_user,invalid-email,Pass01,Pass01", "new_user,admin@minishop.vn,Pass01,Pass01",
        "new_user,new@example.com,Pass01,Pass02"})
    void ju05_invalidRegistration(String username, String email, String password, String confirmation) {
        assertThrows(IllegalArgumentException.class, () -> auth.register(username, email, password, confirmation));
        assertEquals(3, DataStore.getInstance().getUsers().size());
    }

    @ParameterizedTest
    @CsvSource({"Abcd1,false", "Abcde1,true", "Abcdefghijklmnopqrs1,true",
        "Abcdefghijklmnopqrst1,false", "abcdef1,false", "Abcdefg,false"})
    void ju06_passwordPartitions(String password, boolean valid) {
        assertEquals(valid, auth.isValidPassword(password));
    }
}

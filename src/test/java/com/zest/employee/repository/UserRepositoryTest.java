package com.zest.employee.repository;

import com.zest.employee.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void testSaveUser() {
        User user = new User();
        user.setName("Yogita Gaware");
        user.setEmail("yogita.repo@gmail.com");
        user.setPassword("encryptedPassword");

        User savedUser = userRepository.save(user);

        assertNotNull(savedUser.getId());
        assertEquals("Yogita Gaware", savedUser.getName());
    }

    @Test
    void testFindByEmail() {
        User user = new User();
        user.setName("Aniket");
        user.setEmail("aniket.repo@gmail.com");
        user.setPassword("encryptedPassword");

        userRepository.save(user);

        Optional<User> foundUser = userRepository.findByEmail("aniket.repo@gmail.com");

        assertTrue(foundUser.isPresent());
        assertEquals("Aniket", foundUser.get().getName());
    }

    @Test
    void testExistsByEmail() {
        User user = new User();
        user.setName("Test User");
        user.setEmail("test.repo@gmail.com");
        user.setPassword("encryptedPassword");

        userRepository.save(user);

        boolean exists = userRepository.existsByEmail("test.repo@gmail.com");

        assertTrue(exists);
    }
}